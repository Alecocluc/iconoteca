package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.RainyLight: ImageVector
    get() {
        if (_RainyLight != null) {
            return _RainyLight!!
        }
        _RainyLight = ImageVector.Builder(
            name = "RainyLight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(167f, 481f)
                lineTo(40f, 226f)
                lineTo(94f, 200f)
                lineTo(220f, 454f)
                lineTo(167f, 481f)
                close()
                moveTo(307f, 761f)
                lineTo(200f, 547f)
                lineTo(253f, 519f)
                lineTo(360f, 733f)
                lineTo(307f, 761f)
                close()
                moveTo(388f, 561f)
                lineTo(221f, 226f)
                lineTo(275f, 200f)
                lineTo(442f, 534f)
                lineTo(388f, 561f)
                close()
                moveTo(475f, 361f)
                lineTo(409f, 227f)
                lineTo(462f, 200f)
                lineTo(528f, 333f)
                lineTo(475f, 361f)
                close()
                moveTo(499f, 760f)
                lineTo(432f, 627f)
                lineTo(485f, 600f)
                lineTo(552f, 733f)
                lineTo(499f, 760f)
                close()
                moveTo(685f, 760f)
                lineTo(518f, 427f)
                lineTo(571f, 399f)
                lineTo(738f, 733f)
                lineTo(685f, 760f)
                close()
                moveTo(747f, 521f)
                lineTo(600f, 227f)
                lineTo(653f, 200f)
                lineTo(800f, 494f)
                lineTo(747f, 521f)
                close()
                moveTo(867f, 761f)
                lineTo(780f, 587f)
                lineTo(833f, 560f)
                lineTo(920f, 734f)
                lineTo(867f, 761f)
                close()
            }
        }.build()
        return _RainyLight!!
    }

@Suppress("ObjectPropertyName")
private var _RainyLight: ImageVector? = null
