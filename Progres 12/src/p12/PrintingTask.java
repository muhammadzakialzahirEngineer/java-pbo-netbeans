package p12;

import java.awt.print.PrinterException;
import java.text.MessageFormat;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.SwingWorker;

public class PrintingTask extends SwingWorker<Object, Object> {

    private JTextArea text;

    private MessageFormat headerFormat;
    private MessageFormat footerFormat;

    private boolean interactive;

    private boolean complete = false;

    public PrintingTask(
            JTextArea text,
            MessageFormat header,
            MessageFormat footer,
            boolean interactive) {

        this.text = text;
        this.headerFormat = header;
        this.footerFormat = footer;
        this.interactive = interactive;
    }

    @Override
    protected Object doInBackground() {

        try {

            complete = text.print(
                    headerFormat,
                    footerFormat,
                    true,
                    null,
                    null,
                    interactive
            );

        } catch (PrinterException ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Gagal mencetak"
            );

        }

        return null;
    }

    @Override
    protected void done() {

        if (complete) {

            JOptionPane.showMessageDialog(
                    null,
                    "Cetak berhasil"
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Cetak dibatalkan"
            );

        }

    }
}