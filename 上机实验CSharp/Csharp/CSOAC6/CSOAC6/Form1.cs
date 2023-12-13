using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Data.SqlClient;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;
using MySql.Data.MySqlClient;

namespace CSOAC6
{
    public partial class Form1 : Form
    {
        private MySqlConnection connection;
        private string connectionString = "server=localhost;port=3306;user=root;password=root;database=mysql";

        public Form1()
        {
            InitializeComponent();
            connection = new MySqlConnection(connectionString);
        }

        private void MainForm_Load(object sender, EventArgs e)
        {
            RefreshContactList();
        }

        private void RefreshContactList()
        {
            using (MySqlCommand command = new MySqlCommand("SELECT * FROM 通讯录", connection))
            {
                connection.Open();
                MySqlDataAdapter adapter = new MySqlDataAdapter(command);
                DataTable dataTable = new DataTable();
                adapter.Fill(dataTable);
                dataGridView1.DataSource = dataTable;
            }
        }

        private void button1_Click(object sender, EventArgs e)
        {
            string name = textBox1.Text;
            string phoneNumber = textBox2.Text;

            using (MySqlCommand command = new MySqlCommand("INSERT INTO 通讯录 (姓名, 电话号码) VALUES (@Name, @PhoneNumber)", connection))
            {
                command.Parameters.AddWithValue("@Name", name);
                command.Parameters.AddWithValue("@PhoneNumber", phoneNumber);

                connection.Open();
                int rowsAffected = command.ExecuteNonQuery();

                if (rowsAffected > 0)
                {
                    MessageBox.Show("联系人已添加。");
                    RefreshContactList();
                }
                else
                {
                    MessageBox.Show("添加联系人失败。");
                }
            }
        }

        private void button2_Click(object sender, EventArgs e)
        {
            string name = textBox1.Text;

            using (MySqlCommand command = new MySqlCommand("DELETE FROM 通讯录 WHERE 姓名 = @Name", connection))
            {
                command.Parameters.AddWithValue("@Name", name);

                connection.Open();
                int rowsAffected = command.ExecuteNonQuery();

                if (rowsAffected > 0)
                {
                    MessageBox.Show("联系人已删除。");
                    RefreshContactList();
                }
                else
                {
                    MessageBox.Show("删除联系人失败。");
                }
            }
        }

        private void textBox1_TextChanged(object sender, EventArgs e)
        {

        }

        private void textBox2_TextChanged(object sender, EventArgs e)
        {

        }

        private void button3_Click(object sender, EventArgs e)
        {
            string name = textBox1.Text;

            using (MySqlCommand command = new MySqlCommand("SELECT * FROM 通讯录 WHERE 姓名 = @Name", connection))
            {
                command.Parameters.AddWithValue("@Name", name);

                connection.Open();
                MySqlDataAdapter adapter = new MySqlDataAdapter(command);
                DataTable dataTable = new DataTable();
                adapter.Fill(dataTable);

                if (dataTable.Rows.Count > 0)
                {
                    dataGridView1.DataSource = dataTable;
                }
                else
                {
                    MessageBox.Show("未找到联系人。");
                }
            }
        }

        private void button4_Click(object sender, EventArgs e)
        {
            string name = textBox1.Text;
            string newPhoneNumber = textBox2.Text;

            using (MySqlCommand command = new MySqlCommand("UPDATE 通讯录 SET 电话号码 = @NewPhoneNumber WHERE 姓名 = @Name", connection))
            {
                command.Parameters.AddWithValue("@NewPhoneNumber", newPhoneNumber);
                command.Parameters.AddWithValue("@Name", name);

                connection.Open();
                int rowsAffected = command.ExecuteNonQuery();

                if (rowsAffected > 0)
                {
                    MessageBox.Show("联系人已更新。");
                    RefreshContactList();
                }
                else
                {
                    MessageBox.Show("更新联系人失败。");
                }
            }
        }

        private void dataGridView1_CellContentClick(object sender, DataGridViewCellEventArgs e)
        {

        }
    }
}
