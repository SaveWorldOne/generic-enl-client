package com.bensiebert.saveworld.genl;

import com.bensiebert.codelib.enl.Client;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;

public class Main {

    public static void main(String[] args) {
        HashMap<String, String> parsed = new HashMap<>();

        String host = parsed.getOrDefault("host", "localhost");
        int port = Integer.parseInt(parsed.getOrDefault("port", "7845"));

        Client c = new Client(host, port, (client) -> {

            Thread si = new Thread() {
                @Override
                public void run() {
                    super.run();
                    BufferedReader buffer = new BufferedReader(new InputStreamReader(System.in));


                    while (true) {
                        try {
                            System.out.print("genl> ");
                            String command = buffer.readLine();
                            if (command.equals("exit")) {
                                client.send("exit");
                                client.close();
                                System.exit(0);
                            } else if (command.equals("")) {
                                continue;
                            }

                            client.send(command);
                            String res = client.getResponse();
                            System.out.println(res.replace("\u0001", "\n"));
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
                }
            };
            si.start();

            return null;
        }, (String message) -> {
            return null;
        });

    }
}
