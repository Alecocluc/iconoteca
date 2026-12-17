package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Monero: ImageVector
    get() {
        if (_Monero != null) {
            return _Monero!!
        }
        _Monero = ImageVector.Builder(
            name = "Monero",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.365f, 0f, 0f, 5.373f, 0f, 12.015f)
                curveToRelative(0f, 1.335f, 0.228f, 2.607f, 0.618f, 3.81f)
                horizontalLineToRelative(3.577f)
                verticalLineTo(5.729f)
                lineTo(12f, 13.545f)
                lineToRelative(7.805f, -7.815f)
                verticalLineToRelative(10.095f)
                horizontalLineToRelative(3.577f)
                curveToRelative(0.389f, -1.203f, 0.618f, -2.475f, 0.618f, -3.81f)
                curveTo(24f, 5.375f, 18.635f, 0f, 12f, 0f)
                close()
                moveToRelative(-1.788f, 15.307f)
                lineToRelative(-3.417f, -3.421f)
                verticalLineToRelative(6.351f)
                horizontalLineTo(1.758f)
                curveTo(3.87f, 21.689f, 7.678f, 24f, 12f, 24f)
                reflectiveCurveToRelative(8.162f, -2.311f, 10.245f, -5.764f)
                horizontalLineToRelative(-5.04f)
                verticalLineToRelative(-6.351f)
                lineToRelative(-3.386f, 3.421f)
                lineToRelative(-1.788f, 1.79f)
                lineToRelative(-1.814f, -1.79f)
                horizontalLineToRelative(-0.005f)
                close()
            }
        }.build()
        return _Monero!!
    }

@Suppress("ObjectPropertyName")
private var _Monero: ImageVector? = null
