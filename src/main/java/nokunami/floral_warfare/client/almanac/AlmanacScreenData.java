package nokunami.floral_warfare.client.almanac;

public class AlmanacScreenData {
    private static AlmanacPage page = AlmanacPage.HOME;

    public static AlmanacPage getPage() { return page; }
    public static void setPage(AlmanacPage almanacPage) { page = almanacPage; }
}