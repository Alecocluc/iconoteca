package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChannelShare48: ImageVector
    get() {
        if (_ChannelShare48 != null) {
            return _ChannelShare48!!
        }
        _ChannelShare48 = ImageVector.Builder(
            name = "ChannelShare48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.47f, 6f)
                horizontalLineToRelative(12.05f)
                curveTo(28.1f, 6f, 31f, 8.9f, 31f, 12.47f)
                verticalLineToRelative(0.28f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-0.28f)
                curveToRelative(0f, -2.19f, -1.78f, -3.97f, -3.98f, -3.97f)
                horizontalLineTo(12.48f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -3.98f, 3.97f)
                verticalLineToRelative(12.05f)
                curveToRelative(0f, 2.2f, 1.78f, 3.98f, 3.97f, 3.98f)
                horizontalLineTo(24.1f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0.12f, 2.5f)
                horizontalLineTo(12.47f)
                arcTo(6.48f, 6.48f, 0f, false, true, 6f, 24.52f)
                verticalLineTo(12.48f)
                curveTo(6f, 8.9f, 8.9f, 6f, 12.47f, 6f)
                close()
                moveTo(26.5f, 29.5f)
                arcToRelative(3f, 3f, 0f, true, false, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, -6f, 0f)
                close()
                moveTo(17f, 35.75f)
                verticalLineToRelative(-0.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineToRelative(0.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(12.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-12.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineTo(23.91f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -0.12f, -2.5f)
                horizontalLineToRelative(11.96f)
                curveTo(39.2f, 17f, 42f, 19.8f, 42f, 23.25f)
                verticalLineToRelative(12.5f)
                curveTo(42f, 39.2f, 39.2f, 42f, 35.75f, 42f)
                horizontalLineToRelative(-12.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 17f, 35.75f)
                close()
                moveToRelative(1.5f, -20.25f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _ChannelShare48!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelShare48: ImageVector? = null
