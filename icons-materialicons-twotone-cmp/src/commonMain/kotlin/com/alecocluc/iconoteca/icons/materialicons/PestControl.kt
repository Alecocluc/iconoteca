package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PestControl: ImageVector
    get() {
        if (_PestControl != null) {
            return _PestControl!!
        }
        _PestControl = ImageVector.Builder(
            name = "PestControl",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 9f)
                curveToRelative(-2.21f, 0f, -4f, 2.24f, -4f, 5f)
                reflectiveCurveToRelative(1.79f, 5f, 4f, 5f)
                reflectiveCurveToRelative(4f, -2.24f, 4f, -5f)
                reflectiveCurveToRelative(-1.79f, -5f, -4f, -5f)
                close()
                moveToRelative(1f, 8f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                close()
                moveToRelative(0.88f, -9.64f)
                curveTo(13.62f, 6.57f, 12.88f, 6f, 12f, 6f)
                reflectiveCurveToRelative(-1.62f, 0.57f, -1.88f, 1.36f)
                curveTo(10.71f, 7.13f, 11.34f, 7f, 12f, 7f)
                reflectiveCurveToRelative(1.29f, 0.13f, 1.88f, 0.36f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 15f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-3.07f)
                curveToRelative(-0.05f, -0.39f, -0.12f, -0.77f, -0.22f, -1.14f)
                lineToRelative(2.58f, -1.49f)
                lineToRelative(-1f, -1.73f)
                lineTo(16.92f, 10f)
                curveToRelative(-0.28f, -0.48f, -0.62f, -0.91f, -0.99f, -1.29f)
                curveToRelative(0.1f, -0.56f, 0.2f, -1.69f, -0.58f, -2.89f)
                lineTo(17f, 4.17f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(-1.72f, 1.72f)
                curveToRelative(-1.68f, -0.89f, -3.1f, -0.33f, -3.73f, 0f)
                lineTo(8.41f, 2.76f)
                lineTo(7f, 4.17f)
                lineToRelative(1.65f, 1.65f)
                curveToRelative(-0.78f, 1.2f, -0.68f, 2.34f, -0.58f, 2.89f)
                curveToRelative(-0.37f, 0.39f, -0.71f, 0.82f, -0.99f, 1.29f)
                lineTo(4.71f, 8.63f)
                lineToRelative(-1f, 1.73f)
                lineToRelative(2.58f, 1.49f)
                curveToRelative(-0.1f, 0.37f, -0.17f, 0.75f, -0.22f, 1.14f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.07f)
                curveToRelative(0.05f, 0.39f, 0.12f, 0.77f, 0.22f, 1.14f)
                lineToRelative(-2.58f, 1.49f)
                lineToRelative(1f, 1.73f)
                lineTo(7.08f, 18f)
                curveToRelative(1.08f, 1.81f, 2.88f, 3f, 4.92f, 3f)
                reflectiveCurveToRelative(3.84f, -1.19f, 4.92f, -3f)
                lineToRelative(2.37f, 1.37f)
                lineToRelative(1f, -1.73f)
                lineToRelative(-2.58f, -1.49f)
                curveToRelative(0.1f, -0.37f, 0.17f, -0.75f, 0.22f, -1.14f)
                horizontalLineTo(21f)
                close()
                moveToRelative(-9f, -9f)
                curveToRelative(0.88f, 0f, 1.62f, 0.57f, 1.88f, 1.36f)
                curveTo(13.29f, 7.13f, 12.66f, 7f, 12f, 7f)
                reflectiveCurveToRelative(-1.29f, 0.13f, -1.88f, 0.36f)
                curveTo(10.38f, 6.57f, 11.12f, 6f, 12f, 6f)
                close()
                moveToRelative(0f, 13f)
                curveToRelative(-2.21f, 0f, -4f, -2.24f, -4f, -5f)
                reflectiveCurveToRelative(1.79f, -5f, 4f, -5f)
                reflectiveCurveToRelative(4f, 2.24f, 4f, 5f)
                reflectiveCurveToRelative(-1.79f, 5f, -4f, 5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 11f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _PestControl!!
    }

@Suppress("ObjectPropertyName")
private var _PestControl: ImageVector? = null
