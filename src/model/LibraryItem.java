package model;

public abstract class LibraryItem {

    private final int id;
    private String title;
    private boolean borrowed;
//    استخدمنا private علشان نطبق مفهوم Encapsulation.
//
//يعني نخلي البيانات محمية من التعديل المباشر من خارج الكلاس .

    public LibraryItem(int id, String title) {        //الـ Constructor مسؤول عن تجهيز الـ Object وقت إنشائه.              
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be a positive number.");
        }   //قيمة غير صالحة
        this.id = id;       //الـ Variable الموجودة داخل الـ Object.
        setTitle(title);   //method call
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {       //Method Declaration
        this.title = requireText(title, "Title");     //requireTex() تتأكد إن القيمة صحيحة
    }

    public boolean isBorrowed() {
        return borrowed;
    }

    public boolean borrow() {    //وظيفتها استعارة العنصر
        if (borrowed) {
            return false;
        }
        borrowed = true;
        return true;
    }

    public boolean returnItem() {
        if (!borrowed) {
            return false;
        }
        borrowed = false;
        return true;
    }

    public abstract String getDetails();       // Each subclass decides how to describe itself and what it charges

    public abstract int calculateLateFee(int daysLate);

    protected static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {            //value.isBlank() يعني النص فاضي أو مكون من مسافات فقط.
            throw new IllegalArgumentException(field + " is required.");
        }
        return value.trim();     //بتشيل المسافات الزائدة من بداية ونهاية النص
    }

    protected static int requireValidDays(int daysLate) {       //protected لأننا عايزين الـ Child Classes تقدر تستخدمها، وفي نفس الوقت مش عايزينها تكون متاحة بشكل عام لكل الكلاسات.
        if (daysLate < 0) {
            throw new IllegalArgumentException("Days late cannot be negative.");
        }
        return daysLate;
    }
    //requireValidDays تتأكد إن عدد أيام التأخير مش بالسالب

    @Override        //الـ Child Class بتعيد تعريف Method موجودة في الـ Parent Class.
    public String toString() {   //نعرض تفاصيل الكتاب وحالته
        return getDetails() + (borrowed ? "  [Borrowed]" : "  [Available]");
    }
}
        //Abstraction             
//هي إخفاء تفاصيل التنفيذ (Implementation Details)، وإظهار الوظائف الأساسية التي يحتاج المستخدم إلى التعامل معها.
//يعني نهتم بـ What an object does وليس How it does it.