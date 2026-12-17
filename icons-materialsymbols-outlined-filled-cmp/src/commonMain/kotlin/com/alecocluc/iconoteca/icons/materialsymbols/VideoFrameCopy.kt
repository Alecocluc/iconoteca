package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VideoFrameCopy: ImageVector
    get() {
        if (_VideoFrameCopy != null) {
            return _VideoFrameCopy!!
        }
        _VideoFrameCopy = ImageVector.Builder(
            name = "VideoFrameCopy",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 840f)
                quadTo(75.25f, 840f, 57.63f, 822.37f)
                quadTo(40f, 804.75f, 40f, 780f)
                lineTo(40f, 260f)
                lineTo(100f, 260f)
                lineTo(100f, 780f)
                lineTo(800f, 780f)
                lineTo(800f, 840f)
                lineTo(100f, 840f)
                close()
                moveTo(860f, 310f)
                lineTo(860f, 180f)
                lineTo(730f, 180f)
                lineTo(730f, 120f)
                lineTo(860f, 120f)
                quadTo(884f, 120f, 902f, 138f)
                quadTo(920f, 156f, 920f, 180f)
                lineTo(920f, 310f)
                lineTo(860f, 310f)
                close()
                moveTo(160f, 310f)
                lineTo(160f, 180f)
                quadTo(160f, 156f, 178f, 138f)
                quadTo(196f, 120f, 220f, 120f)
                lineTo(350f, 120f)
                lineTo(350f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 310f)
                lineTo(160f, 310f)
                close()
                moveTo(730f, 720f)
                lineTo(730f, 660f)
                lineTo(860f, 660f)
                lineTo(860f, 530f)
                lineTo(920f, 530f)
                lineTo(920f, 660f)
                quadTo(920f, 684f, 902f, 702f)
                quadTo(884f, 720f, 860f, 720f)
                lineTo(730f, 720f)
                close()
                moveTo(220f, 720f)
                quadTo(196f, 720f, 178f, 702f)
                quadTo(160f, 684f, 160f, 660f)
                lineTo(160f, 530f)
                lineTo(220f, 530f)
                lineTo(220f, 660f)
                lineTo(350f, 660f)
                lineTo(350f, 720f)
                lineTo(220f, 720f)
                close()
                moveTo(470f, 568f)
                lineTo(701f, 419f)
                lineTo(470f, 271f)
                lineTo(470f, 568f)
                close()
            }
        }.build()
        return _VideoFrameCopy!!
    }

@Suppress("ObjectPropertyName")
private var _VideoFrameCopy: ImageVector? = null
