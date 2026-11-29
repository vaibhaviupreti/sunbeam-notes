namespace ntest
{
    class Time
    {
    private:
        int hrs;
        int mins;
        int secs;

    public:
        // Declaration
        void input(void);
        // facilitator
        void display(void);
        // setters / mutators
        // this = &t1
        void setHours(int hrs);
        void setMins(int mins);
        void setSecs(int secs);
        // getter / inspector
        int getHours(void);
        int getMins(void);
        int getSecs(void);
        void incSecs(void);
    };
}