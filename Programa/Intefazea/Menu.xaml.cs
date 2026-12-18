using System;
using System.Windows;
using System.Windows.Controls;

namespace Intefazea
{
    public partial class Menu : Window
    {
        public Menu()
        {
            InitializeComponent();
        }

        private void bt_dashboard_Click(object sender, RoutedEventArgs e)
        {
            // Mostrar Dashboard, ocultar Historikoa
            panel_dashboard_izq.Visibility = Visibility.Visible;
            panel_dashboard_der.Visibility = Visibility.Visible;
            panel_historikoa_izq.Visibility = Visibility.Collapsed;
            panel_historikoa_der.Visibility = Visibility.Collapsed;

            // Pestaña activa en color cobre
            bt_dashboard.Style = (Style)FindResource("BotonPrincipal");
            bt_historikoa.Style = (Style)FindResource("BotonSecundario");
        }

        private void bt_historikoa_Click(object sender, RoutedEventArgs e)
        {
            // Mostrar Historikoa, ocultar Dashboard
            panel_historikoa_izq.Visibility = Visibility.Visible;
            panel_historikoa_der.Visibility = Visibility.Visible;
            panel_dashboard_izq.Visibility = Visibility.Collapsed;
            panel_dashboard_der.Visibility = Visibility.Collapsed;

            // Pestaña activa en color cobre
            bt_historikoa.Style = (Style)FindResource("BotonPrincipal");
            bt_dashboard.Style = (Style)FindResource("BotonSecundario");
        }

        private void bt_saioa_itxi_Click(object sender, RoutedEventArgs e)
        {
            MainWindow login = new MainWindow();
            login.Show();
            this.Close();
        }
    }
}