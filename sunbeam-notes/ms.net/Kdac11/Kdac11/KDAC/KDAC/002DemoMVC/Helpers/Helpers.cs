namespace _002DemoMVC.Helpers
{
  public interface ISpellChecker
    {
        void DoSpellCheck(string word);
    }

    public class EnglishSpellChecker : ISpellChecker
    {
        public void DoSpellCheck(string word)
        {
            throw new NotImplementedException();
        }
    }

    public class HindiSpellChecker : ISpellChecker
    {
        public void DoSpellCheck(string word)
        {
            throw new NotImplementedException();
        }
    }
}
