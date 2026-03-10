import java.io.File;
import java.io.IOException;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

public class QRCodeGenerator {

    public static void main(String[] args) {

        String data = "https://www.google.com/search?q=icc&rlz=1C1OPNX_enIN1161IN1161&oq=icc&gs_lcrp=EgZjaHJvbWUyBggAEEUYOTINCAEQABiDARixAxiABDINCAIQABiDARixAxiABDIGCAMQRRg7MhMIBBAuGIMBGMcBGLEDGNEDGIAEMgoIBRAAGLEDGIAEMg0IBhAAGIMBGLEDGIAEMg0IBxAuGMcBGNEDGIAEMgoICBAAGLEDGIAEMhAICRAAGIMBGLEDGIAEGIoF0gEJMjI3MWowajE1qAIIsAIB8QVAWLOqxXuI3_EFQFizqsV7iN8&sourceid=chrome&ie=UTF-8#cobssid=s&sie=m;/g/11yq8w_mgh;5;/m/026y268;dt;fp;1;;;;-1";
        String path = "qrcode.png";
        int width = 300;
        int height = 300;

        QRCodeWriter qrCodeWriter = new QRCodeWriter();

        try {
            BitMatrix bitMatrix = qrCodeWriter.encode(data, BarcodeFormat.QR_CODE, width, height);

            BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);

            for (int x = 0; x < width; x++) {
                for (int y = 0; y < height; y++) {
                    image.setRGB(x, y, bitMatrix.get(x, y) ? 0x000000 : 0xFFFFFF);
                }
            }

            ImageIO.write(image, "PNG", new File(path));

            System.out.println("QR Code generated successfully!");

        } catch (WriterException | IOException e) {
            e.printStackTrace();
        }
    }
}