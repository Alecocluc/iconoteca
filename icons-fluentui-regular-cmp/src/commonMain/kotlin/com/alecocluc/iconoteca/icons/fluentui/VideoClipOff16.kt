package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClipOff16: ImageVector
    get() {
        if (_VideoClipOff16 != null) {
            return _VideoClipOff16!!
        }
        _VideoClipOff16 = ImageVector.Builder(
            name = "VideoClipOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.2f, 12.9f)
                lineToRelative(1.95f, 1.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(2.88f, 3.6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 5.5f)
                verticalLineToRelative(5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 13f)
                horizontalLineToRelative(7f)
                curveToRelative(0.24f, 0f, 0.47f, -0.03f, 0.7f, -0.1f)
                close()
                moveToRelative(-0.9f, -0.9f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.49f, 0.23f, -0.92f, 0.6f, -1.2f)
                lineToRelative(2.9f, 2.9f)
                verticalLineToRelative(2.98f)
                curveToRelative(0f, 0.25f, 0.27f, 0.4f, 0.49f, 0.27f)
                lineToRelative(1.7f, -1.04f)
                lineTo(11.3f, 12f)
                close()
                moveTo(8.73f, 6.62f)
                lineToRelative(1.68f, 1.68f)
                arcToRelative(0.54f, 0.54f, 0f, false, false, -0.17f, -0.76f)
                lineToRelative(-1.51f, -0.92f)
                close()
                moveTo(13f, 10.5f)
                curveToRelative(0f, 0.12f, -0.01f, 0.23f, -0.04f, 0.34f)
                lineToRelative(0.78f, 0.78f)
                curveToRelative(0.17f, -0.34f, 0.26f, -0.72f, 0.26f, -1.12f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(1f, 1f)
                horizontalLineToRelative(5.38f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _VideoClipOff16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipOff16: ImageVector? = null
