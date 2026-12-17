package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GMobiledata: ImageVector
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
                moveTo(340f, 680f)
                quadTo(316f, 680f, 298f, 662f)
                quadTo(280f, 644f, 280f, 620f)
                lineTo(280f, 340f)
                quadTo(280f, 316f, 298f, 298f)
                quadTo(316f, 280f, 340f, 280f)
                lineTo(580f, 280f)
                quadTo(604f, 280f, 620f, 298f)
                quadTo(636f, 316f, 636f, 340f)
                lineTo(340f, 340f)
                lineTo(340f, 620f)
                lineTo(580f, 620f)
                lineTo(580f, 510f)
                lineTo(439f, 510f)
                lineTo(439f, 450f)
                lineTo(640f, 450f)
                lineTo(640f, 620f)
                quadTo(640f, 644f, 622f, 662f)
                quadTo(604f, 680f, 580f, 680f)
                lineTo(340f, 680f)
                close()
            }
        }.build()
        return _GMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _GMobiledata: ImageVector? = null
