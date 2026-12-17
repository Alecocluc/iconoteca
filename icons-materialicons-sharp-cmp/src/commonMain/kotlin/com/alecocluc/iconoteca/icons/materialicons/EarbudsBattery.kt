package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.EarbudsBattery: ImageVector
    get() {
        if (_EarbudsBattery != null) {
            return _EarbudsBattery!!
        }
        _EarbudsBattery = ImageVector.Builder(
            name = "EarbudsBattery",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 7f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(6f)
                verticalLineTo(7f)
                close()
                moveTo(5.38f, 16.5f)
                curveToRelative(-1.04f, 0f, -1.88f, -0.84f, -1.88f, -1.87f)
                verticalLineTo(10f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(6.63f)
                curveTo(2f, 16.49f, 3.51f, 18f, 5.37f, 18f)
                reflectiveCurveToRelative(3.37f, -1.51f, 3.37f, -3.37f)
                verticalLineTo(9.37f)
                curveToRelative(0f, -1.04f, 0.84f, -1.87f, 1.87f, -1.87f)
                curveToRelative(1.04f, 0f, 1.87f, 0.84f, 1.87f, 1.87f)
                verticalLineTo(14f)
                horizontalLineTo(10f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(2f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(9.37f)
                curveTo(14f, 7.51f, 12.49f, 6f, 10.63f, 6f)
                curveTo(8.76f, 6f, 7.25f, 7.51f, 7.25f, 9.37f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 1.04f, -0.84f, 1.88f, -1.87f, 1.88f)
                close()
            }
        }.build()
        return _EarbudsBattery!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudsBattery: ImageVector? = null
