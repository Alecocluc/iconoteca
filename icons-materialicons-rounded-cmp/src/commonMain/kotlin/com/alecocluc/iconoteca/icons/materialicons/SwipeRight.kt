package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SwipeRight: ImageVector
    get() {
        if (_SwipeRight != null) {
            return _SwipeRight!!
        }
        _SwipeRight = ImageVector.Builder(
            name = "SwipeRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 1f)
                curveTo(7.19f, 1f, 3.7f, 3.39f, 2.41f, 5.92f)
                curveToRelative(-0.25f, 0.49f, 0.12f, 1.08f, 0.68f, 1.08f)
                curveToRelative(0.28f, 0f, 0.54f, -0.15f, 0.66f, -0.4f)
                curveToRelative(0.98f, -1.91f, 3.83f, -4.1f, 8.25f, -4.1f)
                curveToRelative(3.03f, 0f, 5.79f, 1.14f, 7.91f, 3f)
                horizontalLineToRelative(-2.16f)
                curveToRelative(-0.41f, 0f, -0.75f, 0.34f, -0.75f, 0.75f)
                reflectiveCurveToRelative(0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(21f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, -0.34f, -0.75f, -0.75f, -0.75f)
                reflectiveCurveToRelative(-0.75f, 0.34f, -0.75f, 0.75f)
                verticalLineToRelative(1.27f)
                arcTo(13.413f, 13.413f, 0f, false, false, 12f, 1f)
                close()
                moveTo(5.2f, 17.43f)
                curveToRelative(0f, -0.65f, 0.6f, -1.13f, 1.24f, -0.99f)
                lineToRelative(3.56f, 0.8f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(0.91f)
                curveToRelative(0.31f, 0f, 0.62f, 0.07f, 0.89f, 0.21f)
                lineToRelative(4.09f, 2.04f)
                curveToRelative(0.77f, 0.38f, 1.21f, 1.22f, 1.09f, 2.07f)
                lineToRelative(-0.63f, 4.46f)
                curveToRelative(-0.14f, 0.99f, -0.99f, 1.72f, -1.98f, 1.72f)
                horizontalLineToRelative(-6.16f)
                curveToRelative(-0.53f, 0f, -1.29f, -0.21f, -1.66f, -0.59f)
                lineToRelative(-4.07f, -4.29f)
                arcToRelative(0.976f, 0.976f, 0f, false, true, -0.28f, -0.69f)
                close()
            }
        }.build()
        return _SwipeRight!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRight: ImageVector? = null
