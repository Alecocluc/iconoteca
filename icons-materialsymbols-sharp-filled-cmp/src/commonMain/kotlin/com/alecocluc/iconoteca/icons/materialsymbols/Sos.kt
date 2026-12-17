package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Sos: ImageVector
    get() {
        if (_Sos != null) {
            return _Sos!!
        }
        _Sos = ImageVector.Builder(
            name = "Sos",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 680f)
                lineTo(340f, 280f)
                lineTo(620f, 280f)
                lineTo(620f, 680f)
                lineTo(340f, 680f)
                close()
                moveTo(40f, 680f)
                lineTo(40f, 620f)
                lineTo(220f, 620f)
                lineTo(220f, 510f)
                lineTo(40f, 510f)
                lineTo(40f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 340f)
                lineTo(100f, 340f)
                lineTo(100f, 450f)
                lineTo(280f, 450f)
                lineTo(280f, 680f)
                lineTo(40f, 680f)
                close()
                moveTo(680f, 680f)
                lineTo(680f, 620f)
                lineTo(860f, 620f)
                lineTo(860f, 510f)
                lineTo(680f, 510f)
                lineTo(680f, 280f)
                lineTo(920f, 280f)
                lineTo(920f, 340f)
                lineTo(740f, 340f)
                lineTo(740f, 450f)
                lineTo(920f, 450f)
                lineTo(920f, 680f)
                lineTo(680f, 680f)
                close()
                moveTo(400f, 620f)
                lineTo(560f, 620f)
                lineTo(560f, 340f)
                lineTo(400f, 340f)
                lineTo(400f, 620f)
                close()
            }
        }.build()
        return _Sos!!
    }

@Suppress("ObjectPropertyName")
private var _Sos: ImageVector? = null
