package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.GMobiledata: ImageVector
    get() {
        if (_GMobiledata != null) {
            return _GMobiledata!!
        }
        _GMobiledata = ImageVector.Builder(
            name = "GMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 680f)
                lineTo(280f, 280f)
                lineTo(636f, 280f)
                lineTo(636f, 340f)
                lineTo(340f, 340f)
                lineTo(340f, 620f)
                lineTo(580f, 620f)
                lineTo(580f, 510f)
                lineTo(439f, 510f)
                lineTo(439f, 450f)
                lineTo(640f, 450f)
                lineTo(640f, 680f)
                lineTo(280f, 680f)
                close()
            }
        }.build()
        return _GMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _GMobiledata: ImageVector? = null
