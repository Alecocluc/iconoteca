package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.ElectricRickshaw: ImageVector
    get() {
        if (_ElectricRickshaw != null) {
            return _ElectricRickshaw!!
        }
        _ElectricRickshaw = ImageVector.Builder(
            name = "ElectricRickshaw",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 11.18f)
                verticalLineTo(9f)
                lineToRelative(-5f, -6f)
                horizontalLineTo(1f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(2.18f)
                curveTo(3.6f, 16.16f, 4.7f, 17f, 6f, 17f)
                reflectiveCurveToRelative(2.4f, -0.84f, 2.82f, -2f)
                horizontalLineToRelative(8.37f)
                curveToRelative(0.48f, 1.34f, 1.86f, 2.25f, 3.42f, 1.94f)
                curveToRelative(1.16f, -0.23f, 2.11f, -1.17f, 2.33f, -2.33f)
                curveToRelative(0.31f, -1.56f, -0.6f, -2.95f, -1.94f, -3.43f)
                close()
                moveTo(18.4f, 9f)
                horizontalLineTo(16f)
                verticalLineTo(6.12f)
                lineTo(18.4f, 9f)
                close()
                moveTo(3f, 5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                horizontalLineTo(3f)
                verticalLineTo(5f)
                close()
                moveToRelative(3f, 10f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(3f, -2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineTo(9f)
                horizontalLineTo(9f)
                verticalLineTo(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(8f)
                horizontalLineTo(9f)
                close()
                moveToRelative(11f, 2f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveTo(7f, 20f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-2f)
                lineToRelative(6f, 3f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _ElectricRickshaw!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricRickshaw: ImageVector? = null
