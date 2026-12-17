package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Pageless: ImageVector
    get() {
        if (_Pageless != null) {
            return _Pageless!!
        }
        _Pageless = ImageVector.Builder(
            name = "Pageless",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(410f, 880f)
                lineTo(100f, 880f)
                quadTo(75.25f, 880f, 57.63f, 862.37f)
                quadTo(40f, 844.75f, 40f, 820f)
                lineTo(40f, 550f)
                lineTo(100f, 550f)
                lineTo(100f, 820f)
                lineTo(410f, 820f)
                lineTo(410f, 880f)
                close()
                moveTo(550f, 880f)
                lineTo(550f, 820f)
                lineTo(860f, 820f)
                lineTo(860f, 550f)
                lineTo(920f, 550f)
                lineTo(920f, 820f)
                quadTo(920f, 844.75f, 902.38f, 862.37f)
                quadTo(884.75f, 880f, 860f, 880f)
                lineTo(550f, 880f)
                close()
                moveTo(40f, 410f)
                lineTo(40f, 140f)
                quadTo(40f, 115.25f, 57.63f, 97.62f)
                quadTo(75.25f, 80f, 100f, 80f)
                lineTo(410f, 80f)
                lineTo(410f, 140f)
                lineTo(100f, 140f)
                lineTo(100f, 410f)
                lineTo(40f, 410f)
                close()
                moveTo(860f, 410f)
                lineTo(860f, 140f)
                lineTo(550f, 140f)
                lineTo(550f, 80f)
                lineTo(860f, 80f)
                quadTo(884.75f, 80f, 902.38f, 97.62f)
                quadTo(920f, 115.25f, 920f, 140f)
                lineTo(920f, 410f)
                lineTo(860f, 410f)
                close()
            }
        }.build()
        return _Pageless!!
    }

@Suppress("ObjectPropertyName")
private var _Pageless: ImageVector? = null
