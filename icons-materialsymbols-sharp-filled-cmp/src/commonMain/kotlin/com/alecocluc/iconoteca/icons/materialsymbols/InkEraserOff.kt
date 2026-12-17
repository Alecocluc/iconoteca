package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.InkEraserOff: ImageVector
    get() {
        if (_InkEraserOff != null) {
            return _InkEraserOff!!
        }
        _InkEraserOff = ImageVector.Builder(
            name = "InkEraserOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(605f, 691f)
                lineTo(503f, 800f)
                lineTo(179f, 800f)
                lineTo(58f, 675f)
                lineTo(313f, 399f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(688f, 602f)
                lineTo(395f, 309f)
                lineTo(595f, 91f)
                lineTo(883f, 393f)
                lineTo(688f, 602f)
                close()
            }
        }.build()
        return _InkEraserOff!!
    }

@Suppress("ObjectPropertyName")
private var _InkEraserOff: ImageVector? = null
