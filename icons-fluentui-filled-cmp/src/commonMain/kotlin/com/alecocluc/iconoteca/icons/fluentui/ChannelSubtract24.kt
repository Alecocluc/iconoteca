package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChannelSubtract24: ImageVector
    get() {
        if (_ChannelSubtract24 != null) {
            return _ChannelSubtract24!!
        }
        _ChannelSubtract24 = ImageVector.Builder(
            name = "ChannelSubtract24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 6.25f)
                curveTo(21f, 4.45f, 19.55f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                curveToRelative(-1.38f, 0f, -2.55f, 0.85f, -3.03f, 2.06f)
                arcTo(2.26f, 2.26f, 0f, true, true, 3f, 9.37f)
                verticalLineToRelative(8.38f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(5.77f)
                arcToRelative(6.47f, 6.47f, 0f, false, true, -0.29f, -6.5f)
                horizontalLineTo(8.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.49f)
                horizontalLineTo(12.8f)
                arcToRelative(6.48f, 6.48f, 0f, false, true, 8.19f, -0.99f)
                verticalLineTo(6.25f)
                close()
                moveTo(8.75f, 9.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.49f)
                horizontalLineTo(8.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.49f)
                horizontalLineToRelative(0.1f)
                close()
                moveTo(5f, 7.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                close()
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                close()
            }
        }.build()
        return _ChannelSubtract24!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelSubtract24: ImageVector? = null
