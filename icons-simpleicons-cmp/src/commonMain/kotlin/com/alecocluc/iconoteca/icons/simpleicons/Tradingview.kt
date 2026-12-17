package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Tradingview: ImageVector
    get() {
        if (_Tradingview != null) {
            return _Tradingview!!
        }
        _Tradingview = ImageVector.Builder(
            name = "Tradingview",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.8654f, 8.2789f)
                curveToRelative(0f, 1.3541f, -1.0978f, 2.4519f, -2.452f, 2.4519f)
                curveToRelative(-1.354f, 0f, -2.4519f, -1.0978f, -2.4519f, -2.452f)
                curveToRelative(0f, -1.354f, 1.0978f, -2.4518f, 2.452f, -2.4518f)
                curveToRelative(1.3541f, 0f, 2.4519f, 1.0977f, 2.4519f, 2.4519f)
                close()
                moveTo(9.75f, 6f)
                horizontalLineTo(0f)
                verticalLineToRelative(4.9038f)
                horizontalLineToRelative(4.8462f)
                verticalLineToRelative(7.2692f)
                horizontalLineTo(9.75f)
                close()
                moveToRelative(8.5962f, 0f)
                horizontalLineTo(24f)
                lineToRelative(-5.1058f, 12.173f)
                horizontalLineToRelative(-5.6538f)
                close()
            }
        }.build()
        return _Tradingview!!
    }

@Suppress("ObjectPropertyName")
private var _Tradingview: ImageVector? = null
