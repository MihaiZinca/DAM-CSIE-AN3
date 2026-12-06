package com.example.sem9;

import android.os.AsyncTask;
import android.util.Log;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;

public class Network extends AsyncTask <URL, Void, InputStream>{

    static String rezultat="";
    @Override
    protected InputStream doInBackground(URL... urls) {
        HttpURLConnection connection;
        try {
            connection= (HttpURLConnection) urls[0].openConnection();
            connection.setRequestMethod("GET");
            InputStream is=connection.getInputStream();
            Log.d("####",is.toString());
            getBNR(is);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return null;
    }

    private void getBNR(InputStream is)
    {
        rezultat="";

        DocumentBuilderFactory dbf=DocumentBuilderFactory.newInstance();
        DocumentBuilder db= null;

        try {
            db = dbf.newDocumentBuilder();
            Document domDoc=db.parse(is);
            domDoc.getDocumentElement().normalize();

            Node cube=null;

            NodeList lista_noduri=domDoc.getDocumentElement().getChildNodes();
            //cautam elemente BODY
            for(int i=0;i<lista_noduri.getLength();i++)
            {
                if(lista_noduri.item(i).getNodeName().toLowerCase().equals("body"))
                {
                    lista_noduri=lista_noduri.item(i).getChildNodes();
                    break;
                }
            }

            //cautam elemente CUBE
            for(int i=0;i<lista_noduri.getLength();i++)
            {
                if(lista_noduri.item(i).getNodeName().toLowerCase().equals("cube"))
                {
                    cube=lista_noduri.item(i);
                    break;
                }
            }

            String dataCurs=((Element)cube).getAttribute("date");
            rezultat+="Data cotatiei: "+dataCurs+"\n";

            NodeList lista_copii=cube.getChildNodes();
            for(int i=0;i<lista_copii.getLength();i++)
            {
                Node curs=lista_copii.item(i);
                String atribut=((Element)curs).getAttribute("currency");
                if(atribut.equals("EUR"))
                    rezultat+="EURO - "+curs.getTextContent()+"\n";
                if(atribut.equals("USD"))
                    rezultat+="US Dolllar - "+curs.getTextContent()+"\n";
                if(atribut.equals("CHF"))
                    rezultat+="CHF - "+curs.getTextContent()+"\n";
            }
        } catch (ParserConfigurationException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SAXException e) {
            throw new RuntimeException(e);
        }

    }
}
