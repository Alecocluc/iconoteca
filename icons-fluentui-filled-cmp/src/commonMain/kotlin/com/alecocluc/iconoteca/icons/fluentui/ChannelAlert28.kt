package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChannelAlert28: ImageVector
    get() {
        if (_ChannelAlert28 != null) {
            return _ChannelAlert28!!
        }
        _ChannelAlert28 = ImageVector.Builder(
            name = "ChannelAlert28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 7.17f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 1.5f, 3.16f)
                arcTo(1.75f, 1.75f, 0f, false, false, 3f, 7.17f)
                close()
                moveToRelative(0.17f, -1.1f)
                arcTo(2.76f, 2.76f, 0f, false, true, 6.5f, 8.74f)
                arcTo(2.75f, 2.75f, 0f, false, true, 3f, 11.4f)
                verticalLineToRelative(9.35f)
                curveTo(3f, 23.1f, 4.9f, 25f, 7.25f, 25f)
                horizontalLineToRelative(7.25f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, -0.35f, -8.5f)
                horizontalLineToRelative(-4.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(5.65f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, 9.6f, -0.5f)
                verticalLineTo(7.25f)
                curveTo(25f, 4.9f, 23.1f, 3f, 20.75f, 3f)
                horizontalLineTo(7.25f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.08f, 3.06f)
                close()
                moveTo(9.75f, 11f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveTo(20.5f, 16f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineToRelative(2.8f)
                lineToRelative(-0.85f, 0.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.85f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.85f)
                lineToRelative(-0.85f, -0.86f)
                verticalLineTo(18.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                close()
                moveToRelative(-1.41f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.82f, 0f)
                horizontalLineTo(19.1f)
                close()
            }
        }.build()
        return _ChannelAlert28!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelAlert28: ImageVector? = null
