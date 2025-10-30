package eu.xfsc.train.tcr.server.service;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import org.springframework.stereotype.Component;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

@Component
public class ResolverUtils {
	
	public static JsonObject readUrl(String uri) throws IOException {
		URL url = new URL(uri);
		InputStream input = url.openStream();
		String urlData= new String(input.readAllBytes(), StandardCharsets.UTF_8);
		return (JsonObject)JsonParser.parseString(urlData);
	}

}

