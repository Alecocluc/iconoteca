package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPersonPulse16: ImageVector
    get() {
        if (_VideoPersonPulse16 != null) {
            return _VideoPersonPulse16!!
        }
        _VideoPersonPulse16 = ImageVector.Builder(
            name = "VideoPersonPulse16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 7f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveTo(0f, 2.75f)
                curveTo(0f, 1.78f, 0.78f, 1f, 1.75f, 1f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(6.6f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(2.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(4f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.26f)
                curveToRelative(-0.26f, 0.3f, -0.48f, 0.64f, -0.66f, 1f)
                horizontalLineTo(5f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.2f)
                curveToRelative(-0.08f, 0.32f, -0.15f, 0.66f, -0.18f, 1f)
                horizontalLineTo(1.75f)
                curveTo(0.78f, 11f, 0f, 10.22f, 0f, 9.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(16f, 8.75f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-5.56f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.47f, 0.3f)
                lineToRelative(-0.59f, 1.37f)
                horizontalLineTo(9f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(0.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.3f)
                lineToRelative(0.22f, -0.5f)
                lineToRelative(0.64f, 1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.93f, 0.02f)
                lineToRelative(0.68f, -1.68f)
                lineToRelative(0.2f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.26f)
                horizontalLineTo(14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.41f)
                lineTo(13f, 10.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, 0.05f)
                lineToRelative(-0.58f, 1.44f)
                lineToRelative(-0.63f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, -0.33f)
                close()
            }
        }.build()
        return _VideoPersonPulse16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonPulse16: ImageVector? = null
