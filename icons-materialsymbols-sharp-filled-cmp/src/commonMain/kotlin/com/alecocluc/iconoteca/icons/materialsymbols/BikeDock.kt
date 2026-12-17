package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.BikeDock: ImageVector
    get() {
        if (_BikeDock != null) {
            return _BikeDock!!
        }
        _BikeDock = ImageVector.Builder(
            name = "BikeDock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(317f, 730f)
                lineTo(380f, 120f)
                lineTo(580f, 120f)
                lineTo(643f, 730f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(440f, 740f)
                lineTo(520f, 740f)
                lineTo(520f, 180f)
                lineTo(440f, 180f)
                lineTo(440f, 740f)
                close()
            }
        }.build()
        return _BikeDock!!
    }

@Suppress("ObjectPropertyName")
private var _BikeDock: ImageVector? = null
