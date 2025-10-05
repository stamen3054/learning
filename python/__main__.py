import pandas, os, json
from deepdiff import DeepDiff
from deepdiff import extract

with open(f"{os.getcwd()}/files/json/left.json") as lf, open(f"{os.getcwd()}/files/json/right.json") as rf:
    lj = json.load(lf)
    rj = json.load(rf)
    ldf = pandas.json_normalize(lj)
    rdf = pandas.json_normalize(rj)

# 获取所有列名的并集
all_columns = sorted(set(ldf.columns) | set(rdf.columns))

# 重新索引两个 DataFrame
ldf = ldf.reindex(columns=all_columns)
rdf = rdf.reindex(columns=all_columns)

# 找出差异
comparison = ldf.T.compare(rdf.T, align_axis=0)
df = comparison

diff = DeepDiff(lj, rj, ignore_order=True, verbose_level=2)

for item in diff.items():
    diff_type, detail = item
    for path, mismatch in detail.items():
        if "dictionary_item_added" == diff_type:
            print(f"added:{extract(rj, path)}")
        elif "dictionary_item_removed" == diff_type:
            print(f"deleted:{path}")
        else:
            print(f"updated:{path}->{detail}")
