namespace _02DemoOOP_Editor
{
    internal class Program
    {
        static void Main(string[] args)
        {


            SpellCheckerFactory spellCheckerFactory = new SpellCheckerFactory();

            Console.WriteLine("1: French, 2: Hindi");
            int choice = Convert.ToInt32(Console.ReadLine());
                
            ISpellChecker spellChecker = spellCheckerFactory.GetSpellChecker(choice);
           
            Editor editor = new Editor(new MadiyaSpellChecker());
            editor.DoSpellCheck("abc");
            Console.ReadLine();
        }
    }

    public class Editor
    {
        private ISpellChecker checker = null;

        public Editor(ISpellChecker someChecker)
        {
            if (someChecker == null)
            {
                checker = new EnglishSpellChecker();
            }
            else
            {
                checker = someChecker;
            }
        }
        public void DoSpellCheck(string word)
        {
         
            checker.SpellCheck(word);
        }
    }

    public interface ISpellChecker
    {
        void SpellCheck(string word);
    }

    public class EnglishSpellChecker : ISpellChecker
    {
        //Consider huge logic + functions w.r.t. English Language
        //Check here

        public void SpellCheck(string word)
        {
            Console.WriteLine("Spell Check done in English for " + word);
        }
    }

    public class FrenchSpellChecker: ISpellChecker
    {
        //Consider huge logic + functions w.r.t. French Language
        //Check here

        public void SpellCheck(string word)
        {
            Console.WriteLine("Spell Check done in French for " + word);
        }
    }


    public class HindiSpellChecker : ISpellChecker
    {
        //Consider huge logic + functions w.r.t. Hindi Language
        //Check here

        public void SpellCheck(string word)
        {
            Console.WriteLine("Spell Check done in Hindi for " + word);
        }
    }

    public class SpellCheckerFactory //Inversion Of Control [IOC]
    {
        public ISpellChecker GetSpellChecker(int choice)
        {
            if (choice == 1)
            {
                return new FrenchSpellChecker();
            }
            else if(choice == 2) 
            {
                return new HindiSpellChecker();
            }
            else
            {
                return null;
            }
        }
    }

    public class MadiyaSpellChecker : ISpellChecker
    {
        public void SpellCheck(string word)
        {
            Console.WriteLine("Madiya Check done!");
        }
    }
}
