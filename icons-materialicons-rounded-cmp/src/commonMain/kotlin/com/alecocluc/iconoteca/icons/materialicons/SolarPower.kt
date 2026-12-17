package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SolarPower: ImageVector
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
                horizontalLineTo(5.6f)
                curveToRelative(-0.94f, 0f, -1.75f, 0.65f, -1.95f, 1.57f)
                lineTo(3.33f, 16f)
                close()
                moveTo(13f, 16f)
                horizontalLineToRelative(7.67f)
                lineToRelative(-0.32f, -1.43f)
                arcTo(2.007f, 2.007f, 0f, false, false, 18.4f, 13f)
                horizontalLineTo(13f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(8.11f, 2f)
                horizontalLineTo(13f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(6.51f)
                curveToRelative(1.28f, 0f, 2.23f, -1.18f, 1.95f, -2.43f)
                lineTo(21.11f, 18f)
                close()
                moveTo(4.49f, 22f)
                horizontalLineTo(11f)
                verticalLineToRelative(-4f)
                horizontalLineTo(2.89f)
                lineToRelative(-0.35f, 1.57f)
                curveTo(2.26f, 20.82f, 3.21f, 22f, 4.49f, 22f)
                close()
                moveTo(12f, 8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(6.59f, 0.62f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, -1.41f)
                lineToRelative(-0.71f, -0.71f)
                arcToRelative(0.996f, 0.996f, 0f, true, false, -1.41f, 1.41f)
                lineToRelative(0.71f, 0.71f)
                curveToRelative(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0f)
                close()
                moveToRelative(-11.77f, 0f)
                lineToRelative(0.71f, -0.71f)
                arcTo(0.996f, 0.996f, 0f, true, false, 6.12f, 6.5f)
                lineToRelative(-0.71f, 0.7f)
                arcToRelative(0.996f, 0.996f, 0f, false, false, 0f, 1.41f)
                curveToRelative(0.39f, 0.4f, 1.02f, 0.4f, 1.41f, 0.01f)
                close()
                moveTo(5f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(15f, 0f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(-8f, 5f)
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
