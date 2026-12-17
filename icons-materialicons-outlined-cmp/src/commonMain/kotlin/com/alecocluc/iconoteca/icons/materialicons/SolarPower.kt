package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.SolarPower: ImageVector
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
                moveTo(20f, 12f)
                horizontalLineTo(4f)
                lineTo(2f, 22f)
                horizontalLineToRelative(20f)
                lineToRelative(-2f, -10f)
                close()
                moveToRelative(-1.64f, 2f)
                lineToRelative(0.4f, 2f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(5.36f)
                close()
                moveTo(11f, 14f)
                verticalLineToRelative(2f)
                horizontalLineTo(5.24f)
                lineToRelative(0.4f, -2f)
                horizontalLineTo(11f)
                close()
                moveToRelative(-6.16f, 4f)
                horizontalLineTo(11f)
                verticalLineToRelative(2f)
                horizontalLineTo(4.44f)
                lineToRelative(0.4f, -2f)
                close()
                moveTo(13f, 20f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(6.16f)
                lineToRelative(0.4f, 2f)
                horizontalLineTo(13f)
                close()
                moveTo(11f, 8f)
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
                horizontalLineToRelative(-2f)
                curveToRelative(0f, 1.65f, -1.35f, 3f, -3f, 3f)
                reflectiveCurveTo(9f, 3.65f, 9f, 2f)
                horizontalLineTo(7f)
                curveToRelative(0f, 2.76f, 2.24f, 5f, 5f, 5f)
                close()
            }
        }.build()
        return _SolarPower!!
    }

@Suppress("ObjectPropertyName")
private var _SolarPower: ImageVector? = null
