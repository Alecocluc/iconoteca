package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Sanitizer: ImageVector
    get() {
        if (_Sanitizer != null) {
            return _Sanitizer!!
        }
        _Sanitizer = ImageVector.Builder(
            name = "Sanitizer",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 6.5f)
                curveToRelative(0f, -0.56f, 0.67f, -1.49f, 1.11f, -2.04f)
                curveToRelative(0.2f, -0.25f, 0.58f, -0.25f, 0.77f, 0f)
                curveToRelative(0.44f, 0.55f, 1.11f, 1.48f, 1.11f, 2.04f)
                curveToRelative(0.01f, 0.83f, -0.66f, 1.5f, -1.49f, 1.5f)
                reflectiveCurveToRelative(-1.5f, -0.67f, -1.5f, -1.5f)
                close()
                moveToRelative(4f, 8.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                curveToRelative(0f, -1.25f, -1.41f, -3.16f, -2.11f, -4.04f)
                arcToRelative(0.489f, 0.489f, 0f, false, false, -0.77f, 0f)
                curveToRelative(-0.71f, 0.88f, -2.12f, 2.79f, -2.12f, 4.04f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                close()
                moveTo(12f, 14f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                reflectiveCurveToRelative(-1f, 0.45f, -1f, 1f)
                verticalLineToRelative(1f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                reflectiveCurveToRelative(1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                reflectiveCurveToRelative(-0.45f, -1f, -1f, -1f)
                close()
                moveToRelative(4f, -2f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -2.97f, 2.16f, -5.43f, 5f, -5.91f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.61f, 0f, 1.19f, 0.11f, 1.72f, 0.31f)
                curveToRelative(0.67f, 0.25f, 0.83f, 1.13f, 0.33f, 1.64f)
                arcToRelative(1f, 1f, 0f, false, true, -1.05f, 0.23f)
                curveToRelative(-0.32f, -0.12f, -0.65f, -0.18f, -1f, -0.18f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.09f)
                curveToRelative(2.84f, 0.48f, 5f, 2.94f, 5f, 5.91f)
                close()
            }
        }.build()
        return _Sanitizer!!
    }

@Suppress("ObjectPropertyName")
private var _Sanitizer: ImageVector? = null
