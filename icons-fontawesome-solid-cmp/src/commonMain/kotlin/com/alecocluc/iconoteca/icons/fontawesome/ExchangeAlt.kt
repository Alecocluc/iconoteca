package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ExchangeAlt: ImageVector
    get() {
        if (_ExchangeAlt != null) {
            return _ExchangeAlt!!
        }
        _ExchangeAlt = ImageVector.Builder(
            name = "ExchangeAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(502.6f, 150.6f)
                lineToRelative(-96f, 96f)
                curveToRelative(-9.2f, 9.2f, -22.9f, 11.9f, -34.9f, 6.9f)
                reflectiveCurveTo(352f, 236.9f, 352f, 224f)
                lineToRelative(0f, -64f)
                lineToRelative(-320f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(14.3f, 96f, 32f, 96f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -12.9f, 7.8f, -24.6f, 19.8f, -29.6f)
                reflectiveCurveToRelative(25.7f, -2.2f, 34.9f, 6.9f)
                lineToRelative(96f, 96f)
                curveToRelative(12.5f, 12.5f, 12.5f, 32.8f, 0f, 45.3f)
                close()
                moveToRelative(-397.3f, 352f)
                lineToRelative(-96f, -96f)
                curveToRelative(-12.5f, -12.5f, -12.5f, -32.8f, 0f, -45.3f)
                lineToRelative(96f, -96f)
                curveToRelative(9.2f, -9.2f, 22.9f, -11.9f, 34.9f, -6.9f)
                reflectiveCurveTo(160f, 275.1f, 160f, 288f)
                lineToRelative(0f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-320f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 12.9f, -7.8f, 24.6f, -19.8f, 29.6f)
                reflectiveCurveToRelative(-25.7f, 2.2f, -34.9f, -6.9f)
                close()
            }
        }.build()
        return _ExchangeAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ExchangeAlt: ImageVector? = null
