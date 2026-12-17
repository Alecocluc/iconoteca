package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.CloseSmall: ImageVector
    get() {
        if (_CloseSmall != null) {
            return _CloseSmall!!
        }
        _CloseSmall = ImageVector.Builder(
            name = "CloseSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 522f)
                lineTo(321f, 681f)
                quadTo(312f, 690f, 300f, 690f)
                quadTo(288f, 690f, 279f, 681f)
                quadTo(270f, 672f, 270f, 660f)
                quadTo(270f, 648f, 279f, 639f)
                lineTo(438f, 480f)
                lineTo(279f, 322f)
                quadTo(270f, 313f, 270f, 301f)
                quadTo(270f, 289f, 279f, 280f)
                quadTo(288f, 271f, 300f, 271f)
                quadTo(312f, 271f, 321f, 280f)
                lineTo(480f, 439f)
                lineTo(638f, 280f)
                quadTo(646f, 271f, 658.5f, 271f)
                quadTo(671f, 271f, 680f, 280f)
                quadTo(689f, 289f, 689f, 301f)
                quadTo(689f, 313f, 680f, 322f)
                lineTo(521f, 480f)
                lineTo(680f, 639f)
                quadTo(689f, 648f, 689f, 660f)
                quadTo(689f, 672f, 680f, 681f)
                quadTo(671f, 690f, 659f, 690f)
                quadTo(647f, 690f, 638f, 681f)
                lineTo(480f, 522f)
                close()
            }
        }.build()
        return _CloseSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CloseSmall: ImageVector? = null
