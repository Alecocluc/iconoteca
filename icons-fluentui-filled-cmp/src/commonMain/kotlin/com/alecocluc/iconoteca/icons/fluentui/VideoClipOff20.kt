package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoClipOff20: ImageVector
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
                moveToRelative(8.08f, 9.49f)
                lineToRelative(-2.15f, 1.43f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.78f, -0.42f)
                verticalLineTo(8.71f)
                lineToRelative(2.93f, 2.93f)
                close()
                moveToRelative(1.85f, -1.22f)
                lineToRelative(-0.15f, 0.1f)
                lineToRelative(5.1f, 5.1f)
                curveToRelative(0.18f, -0.34f, 0.27f, -0.72f, 0.27f, -1.12f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 3f)
                horizontalLineTo(5.12f)
                lineToRelative(4.8f, 4.8f)
                lineToRelative(2.85f, 1.78f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.84f)
                close()
            }
        }.build()
        return _VideoClipOff20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClipOff20: ImageVector? = null
