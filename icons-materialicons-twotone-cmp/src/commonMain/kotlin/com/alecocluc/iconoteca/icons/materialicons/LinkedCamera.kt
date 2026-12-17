package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LinkedCamera: ImageVector
    get() {
        if (_LinkedCamera != null) {
            return _LinkedCamera!!
        }
        _LinkedCamera = ImageVector.Builder(
            name = "LinkedCamera",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 20f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(4.05f)
                lineToRelative(1.83f, -2f)
                horizontalLineTo(15f)
                verticalLineTo(4f)
                horizontalLineTo(9f)
                lineTo(7.17f, 6f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(9f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(11f)
                close()
                moveTo(16f, 2f)
                verticalLineToRelative(1.33f)
                curveToRelative(2.58f, 0f, 4.66f, 2.09f, 4.67f, 4.66f)
                horizontalLineTo(22f)
                arcTo(6.003f, 6.003f, 0f, false, false, 16f, 2f)
                close()
                moveToRelative(0f, 2.67f)
                verticalLineTo(6f)
                curveToRelative(1.11f, 0f, 1.99f, 0.89f, 2f, 1.99f)
                horizontalLineToRelative(1.33f)
                arcTo(3.327f, 3.327f, 0f, false, false, 16f, 4.67f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(14.98f, 10.01f)
                curveToRelative(-0.13f, -0.09f, -0.26f, -0.18f, -0.39f, -0.26f)
                curveToRelative(0.14f, 0.08f, 0.27f, 0.17f, 0.39f, 0.26f)
                close()
                moveTo(17f, 9f)
                arcToRelative(2.015f, 2.015f, 0f, false, false, -1.01f, -1.73f)
                curveTo(15.7f, 7.1f, 15.36f, 7f, 15f, 7f)
                verticalLineTo(6f)
                horizontalLineTo(9.88f)
                lineTo(8.05f, 8f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(16f)
                verticalLineTo(9f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-5f, 10f)
                curveToRelative(-2.76f, 0f, -5f, -2.24f, -5f, -5f)
                reflectiveCurveToRelative(2.24f, -5f, 5f, -5f)
                reflectiveCurveToRelative(5f, 2.24f, 5f, 5f)
                reflectiveCurveToRelative(-2.24f, 5f, -5f, 5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 9f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(0f, 8f)
                curveToRelative(-1.65f, 0f, -3f, -1.35f, -3f, -3f)
                reflectiveCurveToRelative(1.35f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                close()
            }
        }.build()
        return _LinkedCamera!!
    }

@Suppress("ObjectPropertyName")
private var _LinkedCamera: ImageVector? = null
