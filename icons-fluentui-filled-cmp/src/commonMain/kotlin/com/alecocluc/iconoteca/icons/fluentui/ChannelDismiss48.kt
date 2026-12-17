package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChannelDismiss48: ImageVector
    get() {
        if (_ChannelDismiss48 != null) {
            return _ChannelDismiss48!!
        }
        _ChannelDismiss48 = ImageVector.Builder(
            name = "ChannelDismiss48",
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
                moveToRelative(-5.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineTo(35f, 33.58f)
                lineToRelative(-4.3f, -4.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineTo(33.58f, 35f)
                lineToRelative(-4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineTo(35f, 36.42f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(36.42f, 35f)
                lineToRelative(4.3f, -4.3f)
                close()
            }
        }.build()
        return _ChannelDismiss48!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelDismiss48: ImageVector? = null
