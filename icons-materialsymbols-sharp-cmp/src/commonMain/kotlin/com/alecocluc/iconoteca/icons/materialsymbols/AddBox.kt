package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.AddBox: ImageVector
    get() {
        if (_AddBox != null) {
            return _AddBox!!
        }
        _AddBox = ImageVector.Builder(
            name = "AddBox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 680f)
                lineTo(510f, 680f)
                lineTo(510f, 510f)
                lineTo(680f, 510f)
                lineTo(680f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 280f)
                lineTo(450f, 280f)
                lineTo(450f, 450f)
                lineTo(280f, 450f)
                lineTo(280f, 510f)
                lineTo(450f, 510f)
                lineTo(450f, 680f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _AddBox!!
    }

@Suppress("ObjectPropertyName")
private var _AddBox: ImageVector? = null
