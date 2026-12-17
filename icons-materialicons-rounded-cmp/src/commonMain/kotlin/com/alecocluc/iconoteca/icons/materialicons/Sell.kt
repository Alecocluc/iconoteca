package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Sell: ImageVector
    get() {
        if (_Sell != null) {
            return _Sell!!
        }
        _Sell = ImageVector.Builder(
            name = "Sell",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21.41f, 11.41f)
                lineToRelative(-8.83f, -8.83f)
                curveToRelative(-0.37f, -0.37f, -0.88f, -0.58f, -1.41f, -0.58f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(7.17f)
                curveToRelative(0f, 0.53f, 0.21f, 1.04f, 0.59f, 1.41f)
                lineToRelative(8.83f, 8.83f)
                curveToRelative(0.78f, 0.78f, 2.05f, 0.78f, 2.83f, 0f)
                lineToRelative(7.17f, -7.17f)
                curveToRelative(0.78f, -0.78f, 0.78f, -2.04f, -0.01f, -2.83f)
                close()
                moveTo(6.5f, 8f)
                curveTo(5.67f, 8f, 5f, 7.33f, 5f, 6.5f)
                reflectiveCurveTo(5.67f, 5f, 6.5f, 5f)
                reflectiveCurveTo(8f, 5.67f, 8f, 6.5f)
                reflectiveCurveTo(7.33f, 8f, 6.5f, 8f)
                close()
            }
        }.build()
        return _Sell!!
    }

@Suppress("ObjectPropertyName")
private var _Sell: ImageVector? = null
