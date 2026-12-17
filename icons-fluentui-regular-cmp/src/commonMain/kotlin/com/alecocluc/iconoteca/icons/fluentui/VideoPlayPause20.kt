package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoPlayPause20: ImageVector
    get() {
        if (_VideoPlayPause20 != null) {
            return _VideoPlayPause20!!
        }
        _VideoPlayPause20 = ImageVector.Builder(
            name = "VideoPlayPause20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 6.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(1.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(3.5f, 0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(1.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                close()
                moveTo(3f, 6.5f)
                curveToRelative(0f, -0.2f, 0.22f, -0.32f, 0.39f, -0.2f)
                lineToRelative(5.5f, 3.53f)
                curveToRelative(0.15f, 0.1f, 0.14f, 0.32f, -0.01f, 0.42f)
                lineToRelative(-5.5f, 3.46f)
                arcTo(0.25f, 0.25f, 0f, false, true, 3f, 13.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(0.93f, -1.05f)
                arcTo(1.25f, 1.25f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.98f, 1.08f, 1.58f, 1.92f, 1.06f)
                lineToRelative(5.5f, -3.46f)
                curveToRelative(0.77f, -0.5f, 0.77f, -1.62f, 0f, -2.11f)
                lineToRelative(-5.5f, -3.54f)
                close()
            }
        }.build()
        return _VideoPlayPause20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPlayPause20: ImageVector? = null
