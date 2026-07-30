// defined the ts intercase to match exact JSON structure comming from BK 
export interface GridNode{
    active: boolean;
    accumulatedStress:number;

}

export const fetchTick = async (): Promise<GridNode[][]> =>{
    // Fetch the latest grid state from JAVA rest api 
    const renspose = await fetch('http://localhost:7070/api/tick');

    // convert the HTTP responce body into a structured JSON array 
    const data = await renspose.json();

    // returnded the 2d ARRAY of nodes to be used by the react components 
    return data;
}