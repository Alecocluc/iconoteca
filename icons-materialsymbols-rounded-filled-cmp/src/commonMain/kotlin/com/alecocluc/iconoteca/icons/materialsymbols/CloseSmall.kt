package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CloseSmall: ImageVector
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
                lineTo(349.33f, 653f)
                quadTo(340.26f, 662f, 328.16f, 662f)
                quadTo(316.06f, 662f, 307f, 653f)
                quadTo(298f, 644f, 298f, 632f)
                quadTo(298f, 620f, 307f, 611f)
                lineTo(438f, 480f)
                lineTo(307f, 350.33f)
                quadTo(298f, 341.26f, 298f, 329.16f)
                quadTo(298f, 317.06f, 307f, 308f)
                quadTo(316f, 299f, 328f, 299f)
                quadTo(340f, 299f, 349f, 308f)
                lineTo(480f, 439f)
                lineTo(609.67f, 308f)
                quadTo(617.74f, 299f, 630.34f, 299f)
                quadTo(642.94f, 299f, 652f, 308f)
                quadTo(661f, 317f, 661f, 329f)
                quadTo(661f, 341f, 652f, 350f)
                lineTo(521f, 480f)
                lineTo(652f, 610.67f)
                quadTo(661f, 619.74f, 661f, 631.84f)
                quadTo(661f, 643.94f, 652f, 653f)
                quadTo(643f, 662f, 631f, 662f)
                quadTo(619f, 662f, 610f, 653f)
                lineTo(480f, 522f)
                close()
            }
        }.build()
        return _CloseSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CloseSmall: ImageVector? = null
