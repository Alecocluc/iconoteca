package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CloseSmall: ImageVector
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
                moveTo(300f, 702f)
                lineTo(258f, 660f)
                lineTo(438f, 480f)
                lineTo(258f, 301f)
                lineTo(300f, 259f)
                lineTo(480f, 439f)
                lineTo(659f, 259f)
                lineTo(701f, 301f)
                lineTo(521f, 480f)
                lineTo(701f, 660f)
                lineTo(659f, 702f)
                lineTo(480f, 522f)
                lineTo(300f, 702f)
                close()
            }
        }.build()
        return _CloseSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CloseSmall: ImageVector? = null
