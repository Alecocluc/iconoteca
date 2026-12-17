package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPersonPulse20: ImageVector
    get() {
        if (_VideoPersonPulse20 != null) {
            return _VideoPersonPulse20!!
        }
        _VideoPersonPulse20 = ImageVector.Builder(
            name = "VideoPersonPulse20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 10f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveTo(2f, 4.5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(13f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5.76f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1f, -0.66f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2.76f)
                curveToRelative(-0.26f, 0.3f, -0.48f, 0.64f, -0.66f, 1f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(2.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, 0f, 1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 13.5f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(17f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-5.56f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-0.59f, 1.37f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.3f)
                lineToRelative(0.22f, -0.5f)
                lineToRelative(0.64f, 1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.93f, 0.02f)
                lineToRelative(0.68f, -1.68f)
                lineToRelative(0.2f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.26f)
                horizontalLineTo(17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.41f)
                lineTo(16f, 13.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0.05f)
                lineToRelative(-0.58f, 1.44f)
                lineToRelative(-0.63f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, -0.33f)
                close()
            }
        }.build()
        return _VideoPersonPulse20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonPulse20: ImageVector? = null
