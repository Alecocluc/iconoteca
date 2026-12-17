package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.VapeFree: ImageVector
    get() {
        if (_VapeFree != null) {
            return _VapeFree!!
        }
        _VapeFree = ImageVector.Builder(
            name = "VapeFree",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.49f, 21.9f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-2.9f, -2.9f)
                horizontalLineTo(8f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(5.17f)
                lineTo(2.1f, 4.93f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(16.97f, 16.97f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
                moveTo(18.83f, 16f)
                horizontalLineToRelative(1.67f)
                arcToRelative(1.498f, 1.498f, 0f, false, true, 0.97f, 2.64f)
                lineTo(18.83f, 16f)
                close()
                moveToRelative(-8.33f, 1f)
                curveToRelative(-0.28f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                reflectiveCurveToRelative(0.22f, 0.5f, 0.5f, 0.5f)
                reflectiveCurveToRelative(0.5f, -0.22f, 0.5f, -0.5f)
                reflectiveCurveToRelative(-0.22f, -0.5f, -0.5f, -0.5f)
                close()
                moveToRelative(8.35f, -9.27f)
                curveToRelative(0.62f, -0.61f, 1f, -1.45f, 1f, -2.38f)
                curveToRelative(0f, -1.51f, -1f, -2.79f, -2.38f, -3.21f)
                arcToRelative(0.758f, 0.758f, 0f, false, false, -0.97f, 0.72f)
                curveToRelative(0f, 0.33f, 0.21f, 0.62f, 0.52f, 0.71f)
                curveToRelative(0.77f, 0.23f, 1.33f, 0.94f, 1.33f, 1.78f)
                curveToRelative(0f, 0.82f, -0.53f, 1.51f, -1.27f, 1.76f)
                curveToRelative(-0.33f, 0.11f, -0.58f, 0.39f, -0.58f, 0.74f)
                verticalLineTo(8f)
                curveToRelative(0f, 0.37f, 0.27f, 0.69f, 0.64f, 0.75f)
                curveToRelative(1.93f, 0.31f, 3.36f, 2f, 3.36f, 4.02f)
                verticalLineToRelative(1.48f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                reflectiveCurveToRelative(0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-1.49f)
                curveToRelative(0f, -2.22f, -1.28f, -4.14f, -3.15f, -5.03f)
                close()
                moveToRelative(-4.37f, 3.92f)
                horizontalLineToRelative(1.55f)
                curveToRelative(1.05f, 0f, 1.97f, 0.74f, 1.97f, 2.05f)
                verticalLineToRelative(0.55f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.76f, 0.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                verticalLineToRelative(-0.89f)
                curveToRelative(-0.01f, -1.81f, -1.61f, -3.16f, -3.48f, -3.16f)
                horizontalLineToRelative(-1.3f)
                curveToRelative(-1.02f, 0f, -1.94f, -0.73f, -2.07f, -1.75f)
                curveToRelative(-0.12f, -0.95f, 0.46f, -1.7f, 1.3f, -1.93f)
                curveToRelative(0.32f, -0.09f, 0.54f, -0.38f, 0.54f, -0.72f)
                curveToRelative(0f, -0.49f, -0.46f, -0.86f, -0.93f, -0.72f)
                arcToRelative(3.354f, 3.354f, 0f, false, false, -2.42f, 3.24f)
                lineToRelative(3.33f, 3.33f)
                close()
                moveTo(3f, 18.5f)
                curveToRelative(1.33f, 0f, 2.71f, 0.18f, 4f, 0.5f)
                verticalLineToRelative(-3f)
                curveToRelative(-1.29f, 0.32f, -2.67f, 0.5f, -4f, 0.5f)
                curveToRelative(-0.55f, 0f, -1f, 0.45f, -1f, 1f)
                reflectiveCurveToRelative(0.45f, 1f, 1f, 1f)
                close()
            }
        }.build()
        return _VapeFree!!
    }

@Suppress("ObjectPropertyName")
private var _VapeFree: ImageVector? = null
