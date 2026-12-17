package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TapDouble20: ImageVector
    get() {
        if (_TapDouble20 != null) {
            return _TapDouble20!!
        }
        _TapDouble20 = ImageVector.Builder(
            name = "TapDouble20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 3f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -5.04f, 7.7f)
                curveToRelative(-0.3f, 0.16f, -0.57f, 0.36f, -0.82f, 0.61f)
                arcTo(6.5f, 6.5f, 0f, true, true, 15.9f, 9.67f)
                arcToRelative(3.7f, 3.7f, 0f, false, false, -0.93f, -0.57f)
                lineToRelative(0.03f, -0.6f)
                arcTo(5.5f, 5.5f, 0f, false, false, 9.5f, 3f)
                close()
                moveToRelative(4.49f, 5.83f)
                lineTo(14f, 8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -8.62f, 1.82f)
                arcToRelative(4.2f, 4.2f, 0f, false, true, 1.05f, -0.13f)
                arcTo(3.5f, 3.5f, 0f, true, true, 13f, 8.66f)
                lineToRelative(1f, 0.17f)
                close()
                moveTo(9.5f, 6f)
                curveTo(8.67f, 6f, 8f, 6.67f, 8f, 7.5f)
                verticalLineToRelative(4.25f)
                arcToRelative(4.46f, 4.46f, 0f, false, false, -1.87f, -0.25f)
                curveToRelative(-0.45f, 0.05f, -0.91f, 0.2f, -1.3f, 0.52f)
                reflectiveCurveToRelative(-0.67f, 0.77f, -0.82f, 1.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, 0.62f)
                curveToRelative(2.6f, 0.28f, 3.92f, 1.7f, 4.56f, 2.72f)
                curveToRelative(0.48f, 0.78f, 1.4f, 1.41f, 2.43f, 1.23f)
                lineToRelative(1.52f, -0.26f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.92f, -1.6f)
                lineToRelative(0.98f, -2.67f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.91f, -3.33f)
                lineTo(11f, 9.58f)
                verticalLineTo(7.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                close()
                moveTo(9f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(10f)
                curveToRelative(0f, 0.24f, 0.17f, 0.45f, 0.41f, 0.5f)
                lineToRelative(3.35f, 0.58f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.15f, 2f)
                lineToRelative(-0.98f, 2.67f)
                curveToRelative(-0.19f, 0.5f, -0.62f, 0.86f, -1.15f, 0.95f)
                lineToRelative(-1.52f, 0.27f)
                curveToRelative(-0.5f, 0.09f, -1.07f, -0.23f, -1.41f, -0.77f)
                arcToRelative(6.77f, 6.77f, 0f, false, false, -4.65f, -3.1f)
                curveToRelative(0.08f, -0.13f, 0.17f, -0.23f, 0.26f, -0.3f)
                curveToRelative(0.2f, -0.17f, 0.47f, -0.27f, 0.78f, -0.3f)
                curveToRelative(0.64f, -0.07f, 1.42f, 0.14f, 2.04f, 0.45f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 12.5f)
                verticalLineToRelative(-5f)
                close()
            }
        }.build()
        return _TapDouble20!!
    }

@Suppress("ObjectPropertyName")
private var _TapDouble20: ImageVector? = null
