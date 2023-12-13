namespace PHL_Experiment
{
    partial class ChildForm
    {
        /// <summary>
        /// 必需的设计器变量。
        /// </summary>
        private System.ComponentModel.IContainer components = null;

        /// <summary>
        /// 清理所有正在使用的资源。
        /// </summary>
        /// <param name="disposing">如果应释放托管资源，为 true；否则为 false。</param>
        protected override void Dispose(bool disposing)
        {
            if (disposing && (components != null))
            {
                components.Dispose();
            }
            base.Dispose(disposing);
        }

        #region Windows 窗体设计器生成的代码

        /// <summary>
        /// 设计器支持所需的方法 - 不要
        /// 使用代码编辑器修改此方法的内容。
        /// </summary>
        private void InitializeComponent()
        {
            this.rtxBox = new System.Windows.Forms.RichTextBox();
            this.SuspendLayout();
            // 
            // rtxBox
            // 
            this.rtxBox.Dock = System.Windows.Forms.DockStyle.Fill;
            this.rtxBox.Location = new System.Drawing.Point(0, 0);
            this.rtxBox.Name = "rtxBox";
            this.rtxBox.Size = new System.Drawing.Size(292, 260);
            this.rtxBox.TabIndex = 0;
            this.rtxBox.Text = "";
            this.rtxBox.KeyDown += new System.Windows.Forms.KeyEventHandler(this.rtxBox_KeyDown);
            // 
            // ChildForm
            // 
            this.AutoScaleDimensions = new System.Drawing.SizeF(8F, 15F);
            this.AutoScaleMode = System.Windows.Forms.AutoScaleMode.Font;
            this.ClientSize = new System.Drawing.Size(292, 260);
            this.Controls.Add(this.rtxBox);
            this.MaximizeBox = false;
            this.MinimizeBox = false;
            this.Name = "ChildForm";
            this.ShowIcon = false;
            this.Text = "ChildForm";
            this.Load += new System.EventHandler(this.ChildForm_Load);
            this.ResumeLayout(false);

        }

        #endregion

        public System.Windows.Forms.RichTextBox rtxBox;
    }
}