class Solution {
    public boolean isValidSudoku(char[][] board) {
        HashSet<Character>[] rows=new HashSet[9];
        HashSet<Character>[] col=new HashSet[9];
        HashSet<Character>[] boxes=new HashSet[9];
        for(int i=0;i<9;i++)
        {
            rows[i]=new HashSet<>();
            col[i]=new HashSet<>();
            boxes[i]=new HashSet<>();
        }
        for(int i=0;i<9;i++)
        {
            for(int j=0;j<9;j++)
            {
                char ch=board[i][j];
                int index=((i/3)*3)+(j/3);
                if(ch!='.')
                {
                            if(rows[i].contains(ch)||col[j].contains(ch)||boxes[index].contains(ch))
                            return false;
                }
                rows[i].add(ch);
                col[j].add(ch);
                boxes[index].add(ch);
            }
             
        }
        return true;

    }
}
