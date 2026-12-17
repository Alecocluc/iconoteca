package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Lyrics: ImageVector
    get() {
        if (_Lyrics != null) {
            return _Lyrics!!
        }
        _Lyrics = ImageVector.Builder(
            name = "Lyrics",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 550f)
                lineTo(400f, 550f)
                lineTo(400f, 490f)
                lineTo(240f, 490f)
                lineTo(240f, 550f)
                close()
                moveTo(682f, 438f)
                quadTo(650f, 406f, 650f, 360f)
                quadTo(650f, 314f, 682f, 282f)
                quadTo(714f, 250f, 760f, 250f)
                quadTo(773f, 250f, 785.5f, 253f)
                quadTo(798f, 256f, 810f, 261f)
                lineTo(810f, 40f)
                lineTo(960f, 40f)
                lineTo(960f, 100f)
                lineTo(870f, 100f)
                lineTo(870f, 360f)
                quadTo(870f, 406f, 838f, 438f)
                quadTo(806f, 470f, 760f, 470f)
                quadTo(714f, 470f, 682f, 438f)
                close()
                moveTo(240f, 430f)
                lineTo(520f, 430f)
                lineTo(520f, 370f)
                lineTo(240f, 370f)
                lineTo(240f, 430f)
                close()
                moveTo(240f, 310f)
                lineTo(520f, 310f)
                lineTo(520f, 250f)
                lineTo(240f, 250f)
                lineTo(240f, 310f)
                close()
                moveTo(240f, 720f)
                lineTo(80f, 880f)
                lineTo(80f, 140f)
                quadTo(80f, 115f, 97.5f, 97.5f)
                quadTo(115f, 80f, 140f, 80f)
                lineTo(620f, 80f)
                quadTo(645f, 80f, 662.5f, 97.5f)
                quadTo(680f, 115f, 680f, 140f)
                lineTo(680f, 199f)
                quadTo(635f, 223f, 607.5f, 266f)
                quadTo(580f, 309f, 580f, 360f)
                quadTo(580f, 411f, 607.5f, 454f)
                quadTo(635f, 497f, 680f, 521f)
                lineTo(680f, 660f)
                quadTo(680f, 685f, 662.5f, 702.5f)
                quadTo(645f, 720f, 620f, 720f)
                lineTo(240f, 720f)
                close()
            }
        }.build()
        return _Lyrics!!
    }

@Suppress("ObjectPropertyName")
private var _Lyrics: ImageVector? = null
