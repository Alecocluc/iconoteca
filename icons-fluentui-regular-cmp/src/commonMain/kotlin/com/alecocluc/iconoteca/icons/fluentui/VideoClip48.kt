package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoClip48: ImageVector
    get() {
        if (_VideoClip48 != null) {
            return _VideoClip48!!
        }
        _VideoClip48 = ImageVector.Builder(
            name = "VideoClip48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 8f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 14.25f)
                verticalLineToRelative(19.5f)
                curveTo(4f, 37.2f, 6.8f, 40f, 10.25f, 40f)
                horizontalLineToRelative(27.5f)
                curveTo(41.2f, 40f, 44f, 37.2f, 44f, 33.75f)
                verticalLineToRelative(-19.5f)
                curveTo(44f, 10.8f, 41.2f, 8f, 37.75f, 8f)
                horizontalLineToRelative(-27.5f)
                close()
                moveTo(6.5f, 14.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-19.5f)
                close()
                moveTo(18f, 18f)
                verticalLineToRelative(12f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.22f, 1.32f)
                lineToRelative(11f, -6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.64f)
                lineToRelative(-11f, -6f)
                arcTo(1.5f, 1.5f, 0f, false, false, 18f, 18f)
                close()
            }
        }.build()
        return _VideoClip48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoClip48: ImageVector? = null
