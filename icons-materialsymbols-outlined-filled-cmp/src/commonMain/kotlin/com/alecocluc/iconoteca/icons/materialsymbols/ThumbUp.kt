package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ThumbUp: ImageVector
    get() {
        if (_ThumbUp != null) {
            return _ThumbUp!!
        }
        _ThumbUp = ImageVector.Builder(
            name = "ThumbUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(721f, 840f)
                lineTo(254f, 840f)
                lineTo(254f, 328f)
                lineTo(532f, 40f)
                lineTo(565f, 66f)
                quadTo(576f, 74f, 579.5f, 84f)
                quadTo(583f, 94f, 583f, 107f)
                lineTo(583f, 117f)
                lineTo(538f, 328f)
                lineTo(860f, 328f)
                quadTo(883f, 328f, 901.5f, 346.5f)
                quadTo(920f, 365f, 920f, 388f)
                lineTo(920f, 470f)
                quadTo(920f, 481f, 917.5f, 495.5f)
                quadTo(915f, 510f, 910f, 521f)
                lineTo(794f, 789f)
                quadTo(785f, 810f, 764.5f, 825f)
                quadTo(744f, 840f, 721f, 840f)
                close()
                moveTo(194f, 328f)
                lineTo(194f, 840f)
                lineTo(80f, 840f)
                lineTo(80f, 328f)
                lineTo(194f, 328f)
                close()
            }
        }.build()
        return _ThumbUp!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbUp: ImageVector? = null
