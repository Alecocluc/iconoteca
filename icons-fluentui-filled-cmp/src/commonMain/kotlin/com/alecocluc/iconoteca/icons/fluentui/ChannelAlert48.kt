package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChannelAlert48: ImageVector
    get() {
        if (_ChannelAlert48 != null) {
            return _ChannelAlert48!!
        }
        _ChannelAlert48 = ImageVector.Builder(
            name = "ChannelAlert48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                curveToRelative(-2.92f, 0f, -5.38f, 2f, -6.06f, 4.72f)
                arcTo(4f, 4f, 0f, true, true, 6f, 18.21f)
                verticalLineToRelative(17.54f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(11.8f)
                arcToRelative(12.94f, 12.94f, 0f, false, true, -0.31f, -13.5f)
                horizontalLineToRelative(-6.49f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(8.37f)
                arcTo(12.96f, 12.96f, 0f, false, true, 42f, 24.04f)
                verticalLineTo(12.25f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(16f, 20.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(13.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-13.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveTo(7.5f, 12f)
                arcTo(2.49f, 2.49f, 0f, false, false, 5f, 14.5f)
                arcTo(2.5f, 2.5f, 0f, true, false, 7.5f, 12f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-11f, -7f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(3.38f)
                lineToRelative(-0.95f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, 0.72f)
                horizontalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.72f)
                lineToRelative(-0.95f, -1.9f)
                verticalLineTo(33f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
                moveToRelative(-2f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _ChannelAlert48!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelAlert48: ImageVector? = null
