export interface LakeComment {
    id: number; // Primary Key
    name: string | null; // Lake name
    sampleDate: string | null; // Sample date (you may want to adjust the type based on your needs)
    parameter: string | null; // Parameter being commented on
    value: number | null; // Value of the parameter
    resultComment: string | null; // Any remarks associated with the comment
}
