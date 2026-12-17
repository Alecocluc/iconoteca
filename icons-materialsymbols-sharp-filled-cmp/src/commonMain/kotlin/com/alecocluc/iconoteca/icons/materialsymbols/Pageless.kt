package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Pageless: ImageVector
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
                moveTo(40f, 880f)
                lineTo(40f, 550f)
                lineTo(100f, 550f)
                lineTo(100f, 820f)
                lineTo(410f, 820f)
                lineTo(410f, 880f)
                lineTo(40f, 880f)
                close()
                moveTo(550f, 880f)
                lineTo(550f, 820f)
                lineTo(860f, 820f)
                lineTo(860f, 550f)
                lineTo(920f, 550f)
                lineTo(920f, 880f)
                lineTo(550f, 880f)
                close()
                moveTo(40f, 410f)
                lineTo(40f, 80f)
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
                lineTo(920f, 80f)
                lineTo(920f, 410f)
                lineTo(860f, 410f)
                close()
            }
        }.build()
        return _Pageless!!
    }

@Suppress("ObjectPropertyName")
private var _Pageless: ImageVector? = null
