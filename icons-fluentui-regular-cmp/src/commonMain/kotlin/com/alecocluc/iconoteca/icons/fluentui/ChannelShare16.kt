package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChannelShare16: ImageVector
    get() {
        if (_ChannelShare16 != null) {
            return _ChannelShare16!!
        }
        _ChannelShare16 = ImageVector.Builder(
            name = "ChannelShare16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 1f)
                horizontalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 3.5f)
                verticalLineTo(4f)
                horizontalLineTo(9f)
                verticalLineToRelative(-0.5f)
                curveTo(9f, 2.67f, 8.33f, 2f, 7.5f, 2f)
                horizontalLineToRelative(-4f)
                curveTo(2.67f, 2f, 2f, 2.67f, 2f, 3.5f)
                verticalLineToRelative(4f)
                curveTo(2f, 8.33f, 2.67f, 9f, 3.5f, 9f)
                horizontalLineToRelative(5.59f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 1f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 7.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(9f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveTo(6f, 11f)
                verticalLineToRelative(0.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 14f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12.5f, 5f)
                horizontalLineTo(6.91f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(5.59f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7f, 11.5f)
                verticalLineTo(11f)
                horizontalLineTo(6f)
                close()
                moveToRelative(-0.5f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
            }
        }.build()
        return _ChannelShare16!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelShare16: ImageVector? = null
