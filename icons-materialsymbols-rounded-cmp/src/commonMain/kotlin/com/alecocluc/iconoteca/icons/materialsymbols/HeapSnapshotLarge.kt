package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HeapSnapshotLarge: ImageVector
    get() {
        if (_HeapSnapshotLarge != null) {
            return _HeapSnapshotLarge!!
        }
        _HeapSnapshotLarge = ImageVector.Builder(
            name = "HeapSnapshotLarge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(580.5f, 730f)
                quadTo(601f, 730f, 615.5f, 715f)
                quadTo(630f, 700f, 630f, 679.5f)
                quadTo(630f, 659f, 615.42f, 644.5f)
                quadTo(600.83f, 630f, 580f, 630f)
                quadTo(560f, 630f, 545f, 644.58f)
                quadTo(530f, 659.17f, 530f, 680f)
                quadTo(530f, 700f, 545f, 715f)
                quadTo(560f, 730f, 580.5f, 730f)
                close()
                moveTo(378f, 712f)
                quadTo(390f, 712f, 399f, 703f)
                lineTo(603f, 499f)
                quadTo(612f, 490f, 612f, 478f)
                quadTo(612f, 466f, 603f, 457f)
                quadTo(594f, 448f, 582f, 448f)
                quadTo(570f, 448f, 561f, 457f)
                lineTo(357f, 661f)
                quadTo(348f, 670f, 348f, 682f)
                quadTo(348f, 694f, 357f, 703f)
                quadTo(366f, 712f, 378f, 712f)
                close()
                moveTo(380.5f, 530f)
                quadTo(401f, 530f, 415.5f, 515f)
                quadTo(430f, 500f, 430f, 479.5f)
                quadTo(430f, 459f, 415.42f, 444.5f)
                quadTo(400.83f, 430f, 380f, 430f)
                quadTo(360f, 430f, 345f, 444.58f)
                quadTo(330f, 459.17f, 330f, 480f)
                quadTo(330f, 500f, 345f, 515f)
                quadTo(360f, 530f, 380.5f, 530f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(581f, 80f)
                lineTo(800f, 299f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(551f, 266f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(611f, 326f)
                quadTo(586.25f, 326f, 568.63f, 308.37f)
                quadTo(551f, 290.75f, 551f, 266f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 326f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _HeapSnapshotLarge!!
    }

@Suppress("ObjectPropertyName")
private var _HeapSnapshotLarge: ImageVector? = null
