package lesson;

public class Findwinner {
public int winner(int[][] t) {
		// checking rows
	for(int j=1; j<=3; j=j+1)
	{
		int w = 0;
		for(int i=1; i<=3; i=i+1)
		{
			w=w+t[j][i];
		}
		if(w==t[0][0])
		{
			for(int i=1; i<=3; i=i+1)
			{
				if(t[j][i]==0)
				{
					t[0][3]=(j-1)*3+i;
				}
			}
		return w;
		}
	}
	for(int j=1; j<=3; j=j+1)
	{
		int w = 0;
		for(int i=1; i<=3; i=i+1)
		{
			w=w+t[i][j];
		}
		if(w==t[0][0])
		{
			for(int i=1; i<=3; i=i+1)
			{
				if(t[i][j]==0)
				{
					t[0][3]=(i-1)*3+j;
				}
			}
		return w;
		}
		w=0;
		for(int i=1; i<=3; i=i+1)
		{
			w=w+t[i][i];
		}
		if(w==t[0][0])
		{
			for(int i=1; i<=3; i=i+1)
			{
				if(t[i][i]==0)
				{
					t[0][3]=(i-1)*3+i;
				}
			}
		return w;
		}
	}
		int w=0;
		for(int i=1; i<=3; i=i+1)
		{
			w=w+t[i][4-i];
		}
		if(w==t[0][0])
		{
			for(int i=1; i<=3; i=i+1)
			{
				if(t[i][4-i]==0)
				{
					t[0][3]=(i-1)*3+(4-i);
				}
			}
		return w;
		}
		w=0;
		return w;
		
		
	}

}
