using System;
using System.IO;
using System.Net.Sockets;

class Cliente
{
    const string SERVIDOR = "127.0.0.1";
    const int PUERTO = 5000;

    static void Main()
    {
        try
        {
            TcpClient cliente = new TcpClient();
            cliente.Connect(SERVIDOR, PUERTO);

            StreamReader reader = new StreamReader(cliente.GetStream());
            string mensaje = reader.ReadLine();
            Console.WriteLine(mensaje);

            // Zerbitzarira konektatuta mantentzeko
            Console.WriteLine("Zerbitzaritik deskonektatuko da.");
            Console.ReadLine();

            reader.Close();
            cliente.Close();
        }
        catch (Exception)
        {
            Console.WriteLine("ez konektatua");
        }
    }
}