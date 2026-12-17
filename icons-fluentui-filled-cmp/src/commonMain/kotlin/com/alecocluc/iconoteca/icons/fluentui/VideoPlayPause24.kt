package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoPlayPause24: ImageVector
    get() {
        if (_VideoPlayPause24 != null) {
            return _VideoPlayPause24!!
        }
        _VideoPlayPause24 = ImageVector.Builder(
            name = "VideoPlayPause24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-1.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-4.13f)
                curveToRelative(-0.02f, 0.55f, -0.3f, 1.1f, -0.84f, 1.42f)
                lineToRelative(-6.5f, 3.95f)
                arcTo(1.75f, 1.75f, 0f, false, true, 2f, 15.99f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.37f, 1.5f, -2.2f, 2.67f, -1.48f)
                lineToRelative(6.5f, 4.03f)
                curveToRelative(0.53f, 0.33f, 0.8f, 0.87f, 0.83f, 1.41f)
                verticalLineTo(7.75f)
                close()
                moveToRelative(6f, 0f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-1.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _VideoPlayPause24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoPlayPause24: ImageVector? = null
