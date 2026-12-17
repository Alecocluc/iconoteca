package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChannelAdd24: ImageVector
    get() {
        if (_ChannelAdd24 != null) {
            return _ChannelAdd24!!
        }
        _ChannelAdd24 = ImageVector.Builder(
            name = "ChannelAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.77f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -8.2f, 0.98f)
                horizontalLineTo(8.76f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.49f)
                horizontalLineToRelative(3.08f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, 0.3f, 6.5f)
                horizontalLineTo(6.24f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(9.37f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0.22f, -4.3f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-2.5f, 6.5f)
                horizontalLineToRelative(-6.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.49f)
                horizontalLineTo(15.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveTo(3.75f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-5f, 0.5f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _ChannelAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelAdd24: ImageVector? = null
