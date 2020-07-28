package com.cybexo.socialapp.videoEditingModule.previewAndEditVideoModule.textAndStickerOnVideo.photoeditor;




interface BrushViewChangeListener {
    void onViewAdd(BrushDrawingView brushDrawingView);

    void onViewRemoved(BrushDrawingView brushDrawingView);

    void onStartDrawing();

    void onStopDrawing();
}
