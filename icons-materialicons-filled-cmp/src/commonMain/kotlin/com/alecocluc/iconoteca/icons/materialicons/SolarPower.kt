package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SolarPower: ImageVector
    get() {
        if (_SolarPower != null) {
            return _SolarPower!!
        }
        _SolarPower = ImageVector.Builder(
            name = "SolarPower",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.33f, 16f)
                horizontalLineTo(11f)
                verticalLineToRelative(-3f)
                horizontalLineTo(4f)
                close()
                moveTo(13f, 16f)
                horizontalLineToRelative(7.67f)
                lineTo(20f, 13f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(8.11f, 2f)
                horizontalLineTo(13f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(9f)
                close()
                moveTo(2f, 22f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-4f)
                horizontalLineTo(2.89f)
                close()
                moveToRelative(9f, -14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(4.764f, -0.795f)
                lineToRelative(1.415f, -1.414f)
                lineTo(19.3f, 7.912f)
                lineToRelative(-1.414f, 1.414f)
                close()
                moveToRelative(-11.059f, 0.708f)
                lineTo(6.826f, 5.79f)
                lineTo(8.24f, 7.206f)
                lineTo(6.12f, 9.327f)
                close()
                moveTo(3f, 2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(15f, 0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-6f, 5f)
                curveToRelative(2.76f, 0f, 5f, -2.24f, 5f, -5f)
                horizontalLineTo(7f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                close()
            }
        }.build()
        return _SolarPower!!
    }

@Suppress("ObjectPropertyName")
private var _SolarPower: ImageVector? = null
