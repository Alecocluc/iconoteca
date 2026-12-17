package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPersonOff20: ImageVector
    get() {
        if (_VideoPersonOff20 != null) {
            return _VideoPersonOff20!!
        }
        _VideoPersonOff20 = ImageVector.Builder(
            name = "VideoPersonOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(3.3f, 4.01f)
                curveTo(2.57f, 4.11f, 2f, 4.74f, 2f, 5.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(11.8f)
                lineToRelative(1.85f, 1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(12.3f, 13f)
                lineToRelative(0.71f, 0.7f)
                verticalLineTo(15f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4.8f)
                close()
                moveToRelative(-1f, -1f)
                horizontalLineTo(7.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(15f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(0.8f)
                lineToRelative(3.22f, 3.22f)
                lineToRelative(-0.02f, 0.28f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.78f, 2.48f)
                lineTo(11.29f, 12f)
                close()
                moveTo(8.57f, 6.45f)
                lineToRelative(0.73f, 0.72f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.03f, 2.03f)
                lineToRelative(0.72f, 0.73f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.48f, -3.48f)
                close()
                moveTo(17f, 14.5f)
                curveToRelative(0f, 0.1f, -0.03f, 0.2f, -0.1f, 0.29f)
                lineToRelative(0.72f, 0.7f)
                curveToRelative(0.24f, -0.26f, 0.38f, -0.6f, 0.38f, -0.99f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(6.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(9.38f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(9f)
                close()
            }
        }.build()
        return _VideoPersonOff20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPersonOff20: ImageVector? = null
