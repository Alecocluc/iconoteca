package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CloseSmall: ImageVector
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
                moveTo(328.28f, 674f)
                lineTo(286f, 632f)
                lineTo(437.72f, 480f)
                lineTo(286f, 329f)
                lineTo(328.28f, 287f)
                lineTo(480f, 438.61f)
                lineTo(630.72f, 287f)
                lineTo(673f, 329f)
                lineTo(521.28f, 480f)
                lineTo(673f, 632f)
                lineTo(630.72f, 674f)
                lineTo(480f, 522.39f)
                lineTo(328.28f, 674f)
                close()
            }
        }.build()
        return _CloseSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CloseSmall: ImageVector? = null
