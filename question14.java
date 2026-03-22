public class question14 {
    static class Library
    {
        String[] bookNames;
        String[] authorNames;
        int totalBooks;
        Library(int size)
        {
            totalBooks = size;
            bookNames = new String[totalBooks];
            authorNames = new String[totalBooks];
        }

        void acceptDetails(String[] bName, String[] aName)
        {
            for(int i = 0; i<totalBooks; i++)
            { 
                bookNames[i] = bName[i];
                authorNames[i] = aName[i];
            }
            displayBooks();
        }

        void searchBook(String bookName)
        {
            boolean found = false;
            for(int i = 0; i<totalBooks; i++)
            {
                if(bookNames[i].equalsIgnoreCase(bookName))
                {
                    found = true;
                    System.out.println("Yes the given book is availble written by " + authorNames[i]);
                }
            }
            if(!found)
            {
                System.out.println("Book is not availble");
            }
        }
        void countBookByAuthor(String authorName)
        {
            int count = 0;
            for(int i = 0; i<totalBooks; i++)
            {
                if(authorNames[i].equalsIgnoreCase(authorName))
                {
                    count++;
                }
            }
            if(count == 0){
                System.out.println("We haven't found any reference of given author");
            } else
            {
            System.out.println("Total " + count + "book is written by " + authorName);
            }
        }
        void displayBooks()
        {
            for(int i = 0; i<totalBooks; i++)
            {
                System.out.println(bookNames[i] + "------->" + authorNames[i]);
            }
        }

    }

    public static void main(String[] args) {
        Library l1 = new Library(4);
        l1.acceptDetails(new String[]{"Atomic Habbit","Can't Hurt me","Mastering Creativity","True: Apologies"}, new String[]{"James Clear", "David Goggins","James Clear","Aacharya Prashant"});
        l1.countBookByAuthor("Mahatma Gandhi");
        l1.searchBook("Atomic");

    }
}
