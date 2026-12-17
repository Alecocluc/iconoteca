package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.LinkedCamera: ImageVector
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
                moveTo(9.5f, 13f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.6f, 2.37f)
                curveToRelative(2.1f, 0.27f, 3.77f, 1.93f, 4.03f, 4.03f)
                curveToRelative(0.04f, 0.34f, 0.32f, 0.6f, 0.66f, 0.6f)
                curveToRelative(0.39f, 0f, 0.71f, -0.34f, 0.66f, -0.73f)
                arcToRelative(6.008f, 6.008f, 0f, false, false, -5.22f, -5.22f)
                curveToRelative(-0.39f, -0.05f, -0.73f, 0.27f, -0.73f, 0.66f)
                curveToRelative(0f, 0.34f, 0.26f, 0.62f, 0.6f, 0.66f)
                close()
                moveToRelative(2.63f, 3.82f)
                arcToRelative(3.338f, 3.338f, 0f, false, false, -2.42f, -2.42f)
                curveToRelative(-0.41f, -0.1f, -0.81f, 0.22f, -0.81f, 0.65f)
                curveToRelative(0f, 0.29f, 0.19f, 0.57f, 0.48f, 0.64f)
                curveToRelative(0.72f, 0.18f, 1.29f, 0.74f, 1.46f, 1.46f)
                curveToRelative(0.07f, 0.29f, 0.34f, 0.48f, 0.64f, 0.48f)
                curveToRelative(0.43f, 0f, 0.75f, -0.4f, 0.65f, -0.81f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 8f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineTo(9.88f)
                curveToRelative(-0.56f, 0f, -1.1f, 0.24f, -1.48f, 0.65f)
                lineTo(7.17f, 5f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(16f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(-5f, 9.5f)
                curveToRelative(-2.48f, 0f, -4.5f, -2.02f, -4.5f, -4.5f)
                reflectiveCurveTo(9.52f, 8.5f, 12f, 8.5f)
                reflectiveCurveToRelative(4.5f, 2.02f, 4.5f, 4.5f)
                reflectiveCurveToRelative(-2.02f, 4.5f, -4.5f, 4.5f)
                close()
            }
        }.build()
        return _LinkedCamera!!
    }

@Suppress("ObjectPropertyName")
private var _LinkedCamera: ImageVector? = null
