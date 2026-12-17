package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HeapSnapshotThumbnail: ImageVector
    get() {
        if (_HeapSnapshotThumbnail != null) {
            return _HeapSnapshotThumbnail!!
        }
        _HeapSnapshotThumbnail = ImageVector.Builder(
            name = "HeapSnapshotThumbnail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 760f)
                lineTo(40f, 200f)
                lineTo(600f, 200f)
                lineTo(600f, 760f)
                lineTo(40f, 760f)
                close()
                moveTo(680f, 440f)
                lineTo(680f, 200f)
                lineTo(920f, 200f)
                lineTo(920f, 440f)
                lineTo(680f, 440f)
                close()
                moveTo(740f, 380f)
                lineTo(860f, 380f)
                lineTo(860f, 260f)
                lineTo(740f, 260f)
                lineTo(740f, 380f)
                close()
                moveTo(100f, 700f)
                lineTo(540f, 700f)
                lineTo(540f, 260f)
                lineTo(100f, 260f)
                lineTo(100f, 700f)
                close()
                moveTo(680f, 760f)
                lineTo(680f, 520f)
                lineTo(920f, 520f)
                lineTo(920f, 760f)
                lineTo(680f, 760f)
                close()
                moveTo(740f, 700f)
                lineTo(860f, 700f)
                lineTo(860f, 580f)
                lineTo(740f, 580f)
                lineTo(740f, 700f)
                close()
                moveTo(100f, 700f)
                lineTo(100f, 260f)
                lineTo(100f, 700f)
                close()
                moveTo(740f, 380f)
                lineTo(740f, 260f)
                lineTo(740f, 380f)
                close()
                moveTo(740f, 700f)
                lineTo(740f, 580f)
                lineTo(740f, 700f)
                close()
                moveTo(420.5f, 630f)
                quadTo(441f, 630f, 455.5f, 615f)
                quadTo(470f, 600f, 470f, 579.5f)
                quadTo(470f, 559f, 455.42f, 544.5f)
                quadTo(440.83f, 530f, 420f, 530f)
                quadTo(400f, 530f, 385f, 544.58f)
                quadTo(370f, 559.17f, 370f, 580f)
                quadTo(370f, 600f, 385f, 615f)
                quadTo(400f, 630f, 420.5f, 630f)
                close()
                moveTo(218f, 624f)
                lineTo(464f, 378f)
                lineTo(422f, 336f)
                lineTo(176f, 582f)
                lineTo(218f, 624f)
                close()
                moveTo(220.5f, 430f)
                quadTo(241f, 430f, 255.5f, 415f)
                quadTo(270f, 400f, 270f, 379.5f)
                quadTo(270f, 359f, 255.42f, 344.5f)
                quadTo(240.83f, 330f, 220f, 330f)
                quadTo(200f, 330f, 185f, 344.58f)
                quadTo(170f, 359.17f, 170f, 380f)
                quadTo(170f, 400f, 185f, 415f)
                quadTo(200f, 430f, 220.5f, 430f)
                close()
            }
        }.build()
        return _HeapSnapshotThumbnail!!
    }

@Suppress("ObjectPropertyName")
private var _HeapSnapshotThumbnail: ImageVector? = null
