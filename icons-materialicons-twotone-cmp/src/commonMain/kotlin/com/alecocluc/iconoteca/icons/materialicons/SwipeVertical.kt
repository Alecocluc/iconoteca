package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.SwipeVertical: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(21.49f, 17.34f)
                lineTo(15.5f, 20f)
                lineToRelative(-4.92f, -1.96f)
                lineToRelative(4.18f, -0.88f)
                lineToRelative(-4.3f, -9.7f)
                curveToRelative(-0.11f, -0.25f, 0f, -0.55f, 0.25f, -0.66f)
                curveToRelative(0.25f, -0.11f, 0.55f, 0f, 0.66f, 0.25f)
                lineToRelative(2.5f, 5.65f)
                lineToRelative(1.61f, -0.71f)
                lineToRelative(4.65f, 0.01f)
                lineToRelative(1.36f, 5.34f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 2f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                horizontalLineTo(4.5f)
                verticalLineTo(4.09f)
                curveToRelative(-1.86f, 2.11f, -3f, 4.88f, -3f, 7.91f)
                reflectiveCurveToRelative(1.14f, 5.79f, 3f, 7.91f)
                verticalLineTo(17f)
                horizontalLineTo(6f)
                verticalLineToRelative(5f)
                horizontalLineTo(1f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(2.02f)
                curveTo(1.13f, 18.18f, 0f, 15.22f, 0f, 12f)
                reflectiveCurveToRelative(1.13f, -6.18f, 3.02f, -8.5f)
                horizontalLineTo(1f)
                verticalLineTo(2f)
                close()
                moveToRelative(19.22f, 8f)
                lineToRelative(-4.15f, 0.01f)
                arcToRelative(0.975f, 0.975f, 0f, false, false, -0.45f, 0.08f)
                lineToRelative(-0.59f, 0.26f)
                lineToRelative(-1.83f, -4.1f)
                curveToRelative(-0.56f, -1.26f, -2.04f, -1.83f, -3.3f, -1.27f)
                reflectiveCurveToRelative(-1.83f, 2.04f, -1.27f, 3.3f)
                lineToRelative(3.3f, 7.45f)
                lineToRelative(-1.87f, 0.39f)
                curveToRelative(-0.19f, 0.05f, -0.99f, 0.27f, -1.36f, 1.21f)
                lineTo(8f, 19.19f)
                lineToRelative(6.78f, 2.67f)
                curveToRelative(0.49f, 0.19f, 1.05f, 0.18f, 1.53f, -0.04f)
                lineToRelative(5.99f, -2.65f)
                curveToRelative(0.89f, -0.4f, 1.37f, -1.38f, 1.13f, -2.32f)
                lineToRelative(-1.36f, -5.34f)
                curveToRelative(-0.22f, -0.86f, -0.97f, -1.47f, -1.85f, -1.51f)
                close()
                moveToRelative(1.27f, 7.34f)
                lineTo(15.5f, 20f)
                lineToRelative(-4.92f, -1.96f)
                lineToRelative(4.18f, -0.88f)
                lineToRelative(-4.3f, -9.7f)
                curveToRelative(-0.11f, -0.25f, 0f, -0.55f, 0.25f, -0.66f)
                curveToRelative(0.25f, -0.11f, 0.55f, 0f, 0.66f, 0.25f)
                lineToRelative(2.5f, 5.65f)
                lineToRelative(1.61f, -0.71f)
                lineToRelative(4.65f, 0.01f)
                lineToRelative(1.36f, 5.34f)
                close()
            }
        }.build()
        return _SwipeVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeVertical: ImageVector? = null
