package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Icons20: ImageVector
    get() {
        if (_Icons20 != null) {
            return _Icons20!!
        }
        _Icons20 = ImageVector.Builder(
            name = "Icons20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, false, false, -3.46f, 6f)
                horizontalLineTo(3.42f)
                curveTo(2.64f, 8f, 2f, 8.64f, 2f, 9.42f)
                curveTo(2f, 12.5f, 4.5f, 15f, 7.58f, 15f)
                horizontalLineToRelative(1.27f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, -0.35f, -1.75f)
                curveToRelative(0f, -1.2f, 0.67f, -2.21f, 1.46f, -2.9f)
                arcToRelative(5.91f, 5.91f, 0f, false, true, 3.99f, -1.4f)
                arcToRelative(3.01f, 3.01f, 0f, false, false, -0.74f, -0.57f)
                arcToRelative(4f, 4f, 0f, false, false, 0.25f, -0.38f)
                horizontalLineToRelative(1.7f)
                curveTo(16.19f, 8f, 17f, 7.18f, 17f, 6.17f)
                curveTo(17f, 5.52f, 16.48f, 5f, 15.83f, 5f)
                horizontalLineToRelative(-1.96f)
                arcTo(4f, 4f, 0f, false, false, 10f, 2f)
                close()
                moveToRelative(7.5f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, 0.72f)
                lineToRelative(-0.22f, 0.38f)
                lineToRelative(-0.02f, 0.02f)
                lineToRelative(-0.32f, 0.54f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -0.77f, 1.86f)
                curveToRelative(-0.16f, 0.56f, -0.37f, 1.31f, -0.74f, 1.94f)
                arcToRelative(2.94f, 2.94f, 0f, false, true, -2.63f, 1.54f)
                curveToRelative(-1.06f, 0f, -1.8f, -0.53f, -2.27f, -1.03f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, -0.59f, -0.81f)
                curveToRelative(-0.6f, 0.6f, -1.06f, 1.3f, -1.44f, 2.06f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.9f, -0.44f)
                arcToRelative(8.47f, 8.47f, 0f, false, true, 3.44f, -3.71f)
                curveToRelative(0.66f, -0.42f, 1.4f, -0.79f, 2.2f, -1.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.38f, -0.93f)
                arcToRelative(13.17f, 13.17f, 0f, false, false, -3.77f, 2.23f)
                arcToRelative(2.85f, 2.85f, 0f, false, true, 0.9f, -2.62f)
                curveToRelative(0.63f, -0.59f, 1.55f, -1f, 2.75f, -1.15f)
                arcToRelative(8.52f, 8.52f, 0f, false, true, 3.8f, 0.37f)
                lineToRelative(0.09f, 0.03f)
                arcToRelative(6.17f, 6.17f, 0f, false, false, 0.41f, 0.1f)
                horizontalLineToRelative(0.01f)
                close()
            }
        }.build()
        return _Icons20!!
    }

@Suppress("ObjectPropertyName")
private var _Icons20: ImageVector? = null
