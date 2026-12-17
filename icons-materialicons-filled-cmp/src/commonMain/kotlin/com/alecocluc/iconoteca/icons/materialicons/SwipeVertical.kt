package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.SwipeVertical: ImageVector
    get() {
        if (_SwipeVertical != null) {
            return _SwipeVertical!!
        }
        _SwipeVertical = ImageVector.Builder(
            name = "SwipeVertical",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.5f)
                horizontalLineToRelative(2.02f)
                curveTo(1.13f, 5.82f, 0f, 8.78f, 0f, 12f)
                reflectiveCurveToRelative(1.13f, 6.18f, 3.02f, 8.5f)
                horizontalLineTo(1f)
                verticalLineTo(22f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(2.91f)
                curveToRelative(-1.86f, -2.11f, -3f, -4.88f, -3f, -7.91f)
                reflectiveCurveToRelative(1.14f, -5.79f, 3f, -7.91f)
                verticalLineTo(7f)
                horizontalLineTo(6f)
                verticalLineTo(2f)
                horizontalLineTo(1f)
                verticalLineToRelative(1.5f)
                close()
                moveToRelative(12.85f, 8.12f)
                lineToRelative(-2.68f, -5.37f)
                arcToRelative(1.498f, 1.498f, 0f, false, false, -2.01f, -0.67f)
                curveToRelative(-0.75f, 0.38f, -1.05f, 1.28f, -0.68f, 2.02f)
                lineToRelative(4.81f, 9.6f)
                lineToRelative(-3.24f, 0.8f)
                curveToRelative(-0.33f, 0.09f, -0.59f, 0.33f, -0.7f, 0.66f)
                lineTo(9f, 19.78f)
                lineToRelative(6.19f, 2.25f)
                curveToRelative(0.5f, 0.17f, 1.28f, 0.02f, 1.75f, -0.22f)
                lineToRelative(5.51f, -2.75f)
                curveToRelative(0.89f, -0.45f, 1.32f, -1.48f, 1f, -2.42f)
                lineToRelative(-1.43f, -4.27f)
                arcToRelative(2f, 2f, 0f, false, false, -1.9f, -1.37f)
                horizontalLineToRelative(-4.56f)
                curveToRelative(-0.31f, 0f, -0.62f, 0.07f, -0.89f, 0.21f)
                lineToRelative(-0.82f, 0.41f)
            }
        }.build()
        return _SwipeVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeVertical: ImageVector? = null
