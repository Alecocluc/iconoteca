package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ElectricRickshaw: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 13f)
                horizontalLineToRelative(0.17f)
                arcTo(3.014f, 3.014f, 0f, false, true, 7f, 11.17f)
                verticalLineTo(10f)
                horizontalLineTo(3f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(16f, -2f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.17f)
                curveToRelative(0.3f, -0.85f, 0.98f, -1.53f, 1.83f, -1.83f)
                verticalLineTo(11f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 11.18f)
                verticalLineTo(9.72f)
                curveToRelative(0f, -0.47f, -0.16f, -0.92f, -0.46f, -1.28f)
                lineTo(16.6f, 3.72f)
                curveToRelative(-0.38f, -0.46f, -0.94f, -0.72f, -1.54f, -0.72f)
                horizontalLineTo(3f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(0.18f)
                curveTo(3.6f, 16.16f, 4.7f, 17f, 6f, 17f)
                reflectiveCurveToRelative(2.4f, -0.84f, 2.82f, -2f)
                horizontalLineToRelative(8.37f)
                arcToRelative(2.996f, 2.996f, 0f, false, false, 5.82f, -1f)
                curveToRelative(-0.01f, -1.3f, -0.85f, -2.4f, -2.01f, -2.82f)
                close()
                moveTo(6f, 15f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(1f, -3.83f)
                arcTo(3.014f, 3.014f, 0f, false, false, 3.17f, 13f)
                horizontalLineTo(3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1.17f)
                close()
                moveTo(7f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(7f, 5f)
                horizontalLineTo(9f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineTo(8f)
                horizontalLineTo(9f)
                verticalLineTo(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(8f)
                close()
                moveToRelative(2f, -6.88f)
                lineTo(18.4f, 9f)
                horizontalLineTo(16f)
                verticalLineTo(6.12f)
                close()
                moveTo(17.17f, 13f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(0.17f)
                curveToRelative(-0.85f, 0.3f, -1.53f, 0.98f, -1.83f, 1.83f)
                close()
                moveTo(20f, 15f)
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
