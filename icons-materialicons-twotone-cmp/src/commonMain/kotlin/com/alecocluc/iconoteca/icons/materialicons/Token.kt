package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Token: ImageVector
    get() {
        if (_Token != null) {
            return _Token!!
        }
        _Token = ImageVector.Builder(
            name = "Token",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(12f, 4.29f)
                lineToRelative(5.91f, 3.28f)
                lineToRelative(-3.01f, 1.67f)
                curveTo(14.17f, 8.48f, 13.14f, 8f, 12f, 8f)
                reflectiveCurveToRelative(-2.17f, 0.48f, -2.9f, 1.24f)
                lineTo(6.09f, 7.57f)
                lineTo(12f, 4.29f)
                close()
                moveToRelative(-1f, 14.87f)
                lineToRelative(-6f, -3.33f)
                verticalLineTo(9.26f)
                lineTo(8.13f, 11f)
                curveToRelative(-0.09f, 0.31f, -0.13f, 0.65f, -0.13f, 1f)
                curveToRelative(0f, 1.86f, 1.27f, 3.43f, 3f, 3.87f)
                verticalLineToRelative(3.29f)
                close()
                moveTo(10f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(3f, 7.16f)
                verticalLineToRelative(-3.28f)
                curveToRelative(1.73f, -0.44f, 3f, -2.01f, 3f, -3.87f)
                curveToRelative(0f, -0.35f, -0.04f, -0.69f, -0.13f, -1.01f)
                lineTo(19f, 9.26f)
                verticalLineToRelative(6.57f)
                lineToRelative(-6f, 3.33f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(21f, 7f)
                lineToRelative(-9f, -5f)
                lineToRelative(-9f, 5f)
                verticalLineToRelative(10f)
                lineToRelative(9f, 5f)
                lineToRelative(9f, -5f)
                verticalLineTo(7f)
                close()
                moveToRelative(-9f, -2.71f)
                lineToRelative(5.91f, 3.28f)
                lineToRelative(-3.01f, 1.67f)
                curveTo(14.17f, 8.48f, 13.14f, 8f, 12f, 8f)
                reflectiveCurveToRelative(-2.17f, 0.48f, -2.9f, 1.24f)
                lineTo(6.09f, 7.57f)
                lineTo(12f, 4.29f)
                close()
                moveToRelative(-1f, 14.87f)
                lineToRelative(-6f, -3.33f)
                verticalLineTo(9.26f)
                lineTo(8.13f, 11f)
                curveToRelative(-0.09f, 0.31f, -0.13f, 0.65f, -0.13f, 1f)
                curveToRelative(0f, 1.86f, 1.27f, 3.43f, 3f, 3.87f)
                verticalLineToRelative(3.29f)
                close()
                moveTo(10f, 12f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                reflectiveCurveToRelative(-2f, -0.9f, -2f, -2f)
                close()
                moveToRelative(3f, 7.16f)
                verticalLineToRelative(-3.28f)
                curveToRelative(1.73f, -0.44f, 3f, -2.01f, 3f, -3.87f)
                curveToRelative(0f, -0.35f, -0.04f, -0.69f, -0.13f, -1.01f)
                lineTo(19f, 9.26f)
                verticalLineToRelative(6.57f)
                lineToRelative(-6f, 3.33f)
                close()
            }
        }.build()
        return _Token!!
    }

@Suppress("ObjectPropertyName")
private var _Token: ImageVector? = null
