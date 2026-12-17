package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChannelArrowLeft16: ImageVector
    get() {
        if (_ChannelArrowLeft16 != null) {
            return _ChannelArrowLeft16!!
        }
        _ChannelArrowLeft16 = ImageVector.Builder(
            name = "ChannelArrowLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2.25f)
                curveToRelative(-0.13f, 0f, -0.25f, 0.01f, -0.37f, 0.04f)
                arcTo(2f, 2f, 0f, false, true, 3.5f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2f)
                curveToRelative(-0.34f, 0f, -0.68f, 0.03f, -1f, 0.1f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, 0.4f)
                curveToRelative(-0.21f, -0.1f, -0.45f, -0.15f, -0.7f, -0.15f)
                close()
                moveTo(5.2f, 9f)
                horizontalLineTo(3.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5.68f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1f, 0f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1.52f)
                curveToRelative(0.03f, -0.34f, 0.1f, -0.68f, 0.19f, -1f)
                close()
                moveToRelative(-0.7f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.5f)
                close()
                moveTo(2f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(13f, 5.75f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-6.85f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, 0.35f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(9.71f, 11f)
                horizontalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(9.7f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                close()
            }
        }.build()
        return _ChannelArrowLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelArrowLeft16: ImageVector? = null
