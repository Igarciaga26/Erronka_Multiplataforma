using System.Text;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Data;
using System.Windows.Documents;
using System.Windows.Input;
using System.Windows.Media;
using System.Windows.Media.Imaging;
using System.Windows.Navigation;
using System.Windows.Shapes;
using System.Net.Http;
using System.Text.Json;

namespace Intefazea
{
    

    public partial class MainWindow : Window
    {
        public MainWindow()
        {
            InitializeComponent();
        }

        private const string PROYECTO = "kripta-3f9da";

        private async void bt_saioa_hasi_Click(object sender, RoutedEventArgs e)
        {
            string user = tb_user.Text;
            string password = tb_password.Password;

            if (user == "" || password == "")
            {
                MessageBox.Show("Bete erabiltzailea eta pasahitza");
                return;
            }

            try
            {
                string url = "https://firestore.googleapis.com/v1/projects/" + PROYECTO
                           + "/databases/(default)/documents/Erabiltzaileak?pageSize=300";

                string respuesta;
                using (HttpClient cliente = new HttpClient())
                {
                    respuesta = await cliente.GetStringAsync(url);
                }

                bool correcto = false;

                JsonDocument json = JsonDocument.Parse(respuesta);
                JsonElement documentos;
                if (json.RootElement.TryGetProperty("documents", out documentos))
                {
                    foreach (JsonElement doc in documentos.EnumerateArray())
                    {
                        JsonElement campos = doc.GetProperty("fields");
                        string usuarioBD = campos.GetProperty("usuario").GetProperty("stringValue").GetString();
                        string passwordBD = campos.GetProperty("pasahitza").GetProperty("stringValue").GetString();

                        if (usuarioBD == user && passwordBD == password)
                        {
                            correcto = true;
                        }
                    }
                }

                if (correcto)
                {
                    Menu menu = new Menu();
                    menu.Show();
                    this.Close();
                }
                else
                {
                    MessageBox.Show("Erabiltzailea edo pasahitza okerra da");
                }
            }
            catch (Exception ex)
            {
                MessageBox.Show("Errorea Firebase-rekin konektatzean: " + ex.Message);
            }
        }

        private void bt_erregistratu_Click(object sender, RoutedEventArgs e)
        {
            Erregistroa erregistratu = new Erregistroa();
            erregistratu.Show();
            this.Close();
        }
    }
}