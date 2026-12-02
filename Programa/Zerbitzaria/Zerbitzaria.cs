using System;
using System.IO;
using System.Net;
using System.Net.Sockets;
using System.Threading;

class Servidor
{
    const string IP = "127.0.0.1";
    const int PUERTO = 5000;

    static void Main()
    {
        TcpListener listener = new TcpListener(IPAddress.Parse(IP), PUERTO);
        listener.Start();
        Console.WriteLine("Zerbitzaria martxan " + IP + ":" + PUERTO);

        while (true)
        {
            TcpClient cliente = listener.AcceptTcpClient();

            // Hilo nuevo para cada cliente
            Thread hilo = new Thread(AtenderCliente);
            hilo.Start(cliente);
        }
    }

    static void AtenderCliente(object parametro)
    {
        TcpClient cliente = (TcpClient)parametro;

        Console.WriteLine("Konektatu da: " + cliente.Client.RemoteEndPoint);

        StreamWriter writer = new StreamWriter(cliente.GetStream());
        writer.AutoFlush = true;
        writer.WriteLine("konektatua");

        writer.Close();
        cliente.Close();
    }
}