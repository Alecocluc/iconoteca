package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SwipeVertical: ImageVector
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
                moveToRelative(20.71f, 7.68f)
                lineToRelative(2.09f, 7.39f)
                lineToRelative(-8.23f, 3.65f)
                lineToRelative(-6.84f, -2.85f)
                lineToRelative(0.61f, -1.62f)
                lineToRelative(3.8f, -0.75f)
                lineToRelative(-4.35f, -9.83f)
                curveToRelative(-0.34f, -0.76f, 0f, -1.64f, 0.76f, -1.98f)
                curveToRelative(0.76f, -0.34f, 1.64f, 0f, 1.98f, 0.76f)
                lineToRelative(2.43f, 5.49f)
                lineToRelative(1.26f, -0.56f)
                lineToRelative(6.49f, 0.3f)
                close()
            }
        }.build()
        return _SwipeVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeVertical: ImageVector? = null
