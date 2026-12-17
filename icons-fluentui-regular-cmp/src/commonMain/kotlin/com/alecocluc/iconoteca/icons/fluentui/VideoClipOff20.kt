package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClipOff20: ImageVector
    get() {
        if (_VideoClipOff20 != null) {
            return _VideoClipOff20!!
        }
        _VideoClipOff20 = ImageVector.Builder(
            name = "VideoClipOff20",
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
                lineToRelative(0.73f, 0.74f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(11f)
                curveToRelative(0.24f, 0f, 0.47f, -0.03f, 0.7f, -0.1f)
                lineToRelative(0.95f, 0.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(15.3f, 16f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                curveToRelative(0f, -0.49f, 0.23f, -0.92f, 0.6f, -1.2f)
                lineTo(8f, 8.7f)
                verticalLineToRelative(3.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.78f, 0.42f)
                lineToRelative(2.15f, -1.43f)
                lineTo(15.3f, 16f)
                close()
                moveTo(9.92f, 7.8f)
                lineToRelative(2.71f, 2.71f)
                lineToRelative(0.15f, -0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.01f, -0.83f)
                lineTo(9.92f, 7.8f)
                close()
                moveTo(17f, 14.5f)
                curveToRelative(0f, 0.12f, -0.01f, 0.23f, -0.04f, 0.34f)
                lineToRelative(0.78f, 0.78f)
                curveToRelative(0.17f, -0.34f, 0.26f, -0.72f, 0.26f, -1.12f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(9.38f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(9f)
                close()
            }
        }.build()
        return _VideoClipOff20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipOff20: ImageVector? = null
