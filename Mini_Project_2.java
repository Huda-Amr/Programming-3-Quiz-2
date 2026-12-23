// Swing classes: JFrame, JPanel, JLabel, JButton...
import javax.swing.*;

// AWT classes: layouts, Color, Font, Dimension...
import java.awt.*;

// the class name must match the file name
public class Mini_Project_2 {

    // the program starts here
    public static void main(String[] args) {

        // create the window with a title
        JFrame frame = new JFrame("Coffee Shop");

        // color the content pane (cream); hidden if panels cover it
        frame.getContentPane().setBackground(new Color(247, 240, 231));

        // window width 700, height 500
        frame.setSize(700, 500);

        // clicking X stops the program
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        /*--------------------------- HEADER (NORTH) ---------------------------*/
        // a row: components one after another, from the left
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT));

        // dark brown background for the header
        header.setBackground(new Color(58, 36, 21));

        // the big title text
        JLabel title = new JLabel("Coffee Shop");

        // white text (foreground = text color)
        title.setForeground(Color.white);

        // font: Arial, bold, size 25
        title.setFont(new Font("Arial", Font.BOLD, 25));

        // category button 1
        JButton btn1 = new JButton("All");

        // category button 2
        JButton btn2 = new JButton("All");

        // category button 3
        JButton btn3 = new JButton("All");

        // category button 4
        JButton btn4 = new JButton("All");

        // put the title in the header
        header.add(title);

        // empty space (30px) between the title and the buttons
        header.add(Box.createHorizontalStrut(30));

        // add button 1 to the header
        header.add(btn1);

        // add button 2 to the header
        header.add(btn2);

        // add button 3 to the header
        header.add(btn3);

        // add button 4 to the header
        header.add(btn4);

        /*--------------------------- MENU ITEMS ---------------------------*/
        // a 3 x 3 table of equal cells, 7px gaps
        JPanel itemsPanel = new JPanel(new GridLayout(3, 3, 7, 7));

        // 10px empty space on the right (top, left, bottom, right)
        itemsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 10));

        // a 2D array: each row = {name, price}
        String[][] items = {
                // item 1
                {"Espresso", "35"},

                // item 2
                {"Espresso", "35"},

                // item 3
                {"Espresso", "35"},

                // item 4
                {"Espresso", "35"},

                // item 5
                {"Espresso", "35"},

                // item 6
                {"Espresso", "35"},

                // item 7
                {"Espresso", "35"},

                // item 8
                {"Espresso", "35"},

                // item 9
                {"Espresso", "35"}

                // end of the array
        };

        // loop over the rows: item = {"Espresso", "35"}
        for (String[] item : items) {
            // build the text: "Espresso (35 EGP)"
            String text = item[0] + " (" + item[1] + " EGP)";

            // a label with the text centered horizontally
            JLabel itemDesc = new JLabel(text, SwingConstants.CENTER);

            // a NEW card for every item
            JPanel container = new JPanel(new BorderLayout());

            // white card
            container.setBackground(Color.white);

            // label in CENTER: it fills the card, so the text is in the middle
            container.add(itemDesc);

            // put the card in the next cell of the grid
            itemsPanel.add(container);

            // end of the loop
        }

        /*--------------------------- ORDER (EAST) ---------------------------*/
        // the order panel (FlowLayout by default)
        JPanel orderDesc = new JPanel();

        // white background
        orderDesc.setBackground(Color.white);

        // placeholder text for the order
        JLabel orderDescText = new JLabel("Order..............................................");

        // put the text in the order panel
        orderDesc.add(orderDescText);

        /*--------------------------- CENTER CONTENT ---------------------------*/
        // holds the menu and the order side by side
        JPanel centerContent = new JPanel(new BorderLayout());

        // 10px padding on all sides
        centerContent.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // menu in CENTER: takes all the space left
        centerContent.add(itemsPanel, BorderLayout.CENTER);

        // order on the right: only its width counts
        centerContent.add(orderDesc, BorderLayout.EAST);

        /*--------------------------- FOOTER (SOUTH) ---------------------------*/
        // a row aligned to the right
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        // Clear button
        JButton clearBtn = new JButton("Clear");

        // Pay button
        JButton payBtn = new JButton("Pay");

        // add Clear to the footer
        footer.add(clearBtn);

        // add Pay to the footer
        footer.add(payBtn);

        /*--------------------------- PUT IT ALL TOGETHER ---------------------------*/
        // header at the top (full width)
        frame.add(header, BorderLayout.NORTH);

        // menu + order in the middle (takes the extra space)
        frame.add(centerContent, BorderLayout.CENTER);

        // buttons at the bottom (full width)
        frame.add(footer, BorderLayout.SOUTH);

        // open the window in the center of the screen
        frame.setLocationRelativeTo(null);

        // show the window (always the last step)
        frame.setVisible(true);
    }
}