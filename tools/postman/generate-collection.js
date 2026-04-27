import fs from "node:fs";
import path from "node:path";

const collectionPath = path.resolve("..", "..", "postman", "btg-funds.postman_collection.json");
const collection = JSON.parse(fs.readFileSync(collectionPath, "utf8"));
console.log(`Loaded ${collection.info.name} with ${collection.item.length} requests`);
