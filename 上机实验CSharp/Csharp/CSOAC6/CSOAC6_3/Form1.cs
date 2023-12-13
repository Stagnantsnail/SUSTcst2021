using System;
using System.Collections;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Data.SqlClient;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace CSOAC6_3
{
    public partial class Form1 : Form
    {
        private string connectionString = "server=localhost;user=root;password=123456;database=mysql;";
        private ArrayList customers = new ArrayList();
        private SqlConnection connection = null;
        private string insertQuery = "INSERT INTO customers (name, address) VALUES ('John', 'Highway 21')";
        private string updateQuery = "UPDATE customers SET address = 'Canyon 123' WHERE name = 'John'";
        //private string findQuery = "SELECT \* FROM customers WHERE name = 'John'";
        public Form1()
        {
            InitializeComponent();
        }

        private void Form1_Load(object sender, EventArgs e)
        {

        }

        private void button1_Click(object sender, EventArgs e)
        {
        }
    }
}
