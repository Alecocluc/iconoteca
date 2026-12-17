package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HeapSnapshotLarge: ImageVector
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
                moveTo(378f, 724f)
                lineTo(624f, 478f)
                lineTo(582f, 436f)
                lineTo(336f, 682f)
                lineTo(378f, 724f)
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
                moveTo(551f, 326f)
                lineTo(551f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 326f)
                lineTo(551f, 326f)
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
