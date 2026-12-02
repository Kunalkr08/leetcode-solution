class Solution {
    using ll=long long;
    class DSU{
    public:
        vector<ll>parent,size;
        DSU(ll n){
            parent.resize(n);
            size.resize(n);
            for(ll i=0; i<n; i++){
                parent[i]=i;
                size[i]=1;
            }
        }

        ll find_par(ll node){
            if(parent[node]==node){
                return parent[node];
            }
            return parent[node]=find_par(parent[node]);
        }

        void union_find(ll a, ll b){
            a=find_par(a);
            b=find_par(b);

            if(a==b) return;

            if(size[a]>=size[b]){
                size[a]+=size[b];
                parent[b]=a;
            }
            else{
                size[b]+=size[a];
                parent[a]=b;
            }
        }
    };
public:
    string smallestStringWithSwaps(string s, vector<vector<int>>&a) {
        ll n=s.size();
        DSU d(n+5);
        for(auto it: a){
            d.union_find(it[0],it[1]);
        }
        map<ll,multiset<char>>mp;
        for(ll i=0; i<n; i++){
            mp[d.find_par(i)].insert(s[i]);
        }
        for(ll i=0; i<n; i++){
            auto it=mp[d.find_par(i)].begin();
            s[i]=*it;
            mp[d.find_par(i)].erase(it);
        }
        return s;
    }
};