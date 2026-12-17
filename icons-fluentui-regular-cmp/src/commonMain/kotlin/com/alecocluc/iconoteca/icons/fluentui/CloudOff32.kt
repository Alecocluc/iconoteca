package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudOff32: ImageVector
    get() {
        if (_CloudOff32 != null) {
            return _CloudOff32!!
        }
        _CloudOff32 = ImageVector.Builder(
            name = "CloudOff32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.57f, 24.99f)
                lineToRelative(4.72f, 4.72f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.42f)
                lineToRelative(-26f, -26f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 1.42f)
                lineToRelative(6.58f, 6.57f)
                curveToRelative(-0.44f, 0.9f, -0.7f, 1.86f, -0.81f, 2.77f)
                curveTo(3.93f, 13.47f, 2f, 16.65f, 2f, 19f)
                arcToRelative(5.9f, 5.9f, 0f, false, false, 1.37f, 3.9f)
                curveTo(4.5f, 24.19f, 6.3f, 25f, 9f, 25f)
                horizontalLineToRelative(14f)
                lineToRelative(0.57f, -0.01f)
                close()
                moveTo(21.6f, 23f)
                horizontalLineTo(9f)
                curveToRelative(-2.3f, 0f, -3.48f, -0.68f, -4.12f, -1.4f)
                arcTo(3.91f, 3.91f, 0f, false, true, 4f, 19f)
                curveToRelative(0f, -1.47f, 1.38f, -4f, 5f, -4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                curveToRelative(0f, -0.7f, 0.13f, -1.46f, 0.4f, -2.2f)
                lineTo(21.58f, 23f)
                close()
                moveToRelative(5.25f, -1.11f)
                curveToRelative(-0.24f, 0.2f, -0.52f, 0.4f, -0.86f, 0.55f)
                lineToRelative(1.47f, 1.48f)
                arcTo(5.61f, 5.61f, 0f, false, false, 30f, 19f)
                curveToRelative(0f, -1.89f, -0.94f, -3.41f, -2.26f, -4.44f)
                arcToRelative(7.73f, 7.73f, 0f, false, false, -3.78f, -1.5f)
                arcToRelative(7.46f, 7.46f, 0f, false, false, -2.7f, -5.2f)
                arcTo(8.46f, 8.46f, 0f, false, false, 16f, 6f)
                curveToRelative(-2.04f, 0f, -3.67f, 0.6f, -4.92f, 1.55f)
                lineToRelative(1.44f, 1.43f)
                curveTo(13.39f, 8.38f, 14.53f, 8f, 16f, 8f)
                curveToRelative(1.3f, 0f, 2.82f, 0.44f, 4f, 1.4f)
                curveToRelative(1.13f, 0.93f, 2f, 2.4f, 2f, 4.6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                curveToRelative(1.3f, 0f, 2.58f, 0.42f, 3.51f, 1.15f)
                arcTo(3.55f, 3.55f, 0f, false, true, 28f, 19f)
                curveToRelative(0f, 1.3f, -0.42f, 2.25f, -1.16f, 2.89f)
                close()
            }
        }.build()
        return _CloudOff32!!
    }

@Suppress("ObjectPropertyName")
private var _CloudOff32: ImageVector? = null
