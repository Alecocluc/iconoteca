package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoClipOff16: ImageVector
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
                moveTo(8.7f, 9.4f)
                lineToRelative(-1.71f, 1.05f)
                arcToRelative(0.32f, 0.32f, 0f, false, true, -0.49f, -0.27f)
                verticalLineTo(7.2f)
                lineToRelative(2.2f, 2.2f)
                close()
                moveToRelative(1.55f, -1.86f)
                curveToRelative(0.27f, 0.17f, 0.33f, 0.51f, 0.17f, 0.76f)
                lineToRelative(3.32f, 3.32f)
                curveToRelative(0.17f, -0.34f, 0.26f, -0.72f, 0.26f, -1.12f)
                verticalLineToRelative(-5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(3.62f, 3.62f)
                lineToRelative(1.5f, 0.92f)
                close()
            }
        }.build()
        return _VideoClipOff16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipOff16: ImageVector? = null
