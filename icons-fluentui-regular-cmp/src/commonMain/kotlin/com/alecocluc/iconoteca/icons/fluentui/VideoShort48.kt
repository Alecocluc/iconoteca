package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoShort48: ImageVector
    get() {
        if (_VideoShort48 != null) {
            return _VideoShort48!!
        }
        _VideoShort48 = ImageVector.Builder(
            name = "VideoShort48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(33.75f, 4f)
                curveTo(37.2f, 4f, 40f, 6.8f, 40f, 10.25f)
                verticalLineToRelative(27.5f)
                curveTo(40f, 41.2f, 37.2f, 44f, 33.75f, 44f)
                horizontalLineToRelative(-19.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 8f, 37.75f)
                verticalLineToRelative(-27.5f)
                curveTo(8f, 6.8f, 10.8f, 4f, 14.25f, 4f)
                horizontalLineToRelative(19.5f)
                close()
                moveToRelative(-19.5f, 2.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(19.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-27.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-19.5f)
                close()
                moveTo(19f, 20f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.74f, -2.17f)
                lineToRelative(7f, 4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 4.34f)
                lineToRelative(-7f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 19f, 28f)
                verticalLineToRelative(-8f)
                close()
            }
        }.build()
        return _VideoShort48!!
    }

@Suppress("ObjectPropertyName")
private var _VideoShort48: ImageVector? = null
