package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChannelAlert16: ImageVector
    get() {
        if (_ChannelAlert16 != null) {
            return _ChannelAlert16!!
        }
        _ChannelAlert16 = ImageVector.Builder(
            name = "ChannelAlert16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.63f, 2.29f)
                arcTo(1.76f, 1.76f, 0f, false, true, 3.75f, 4f)
                arcTo(1.75f, 1.75f, 0f, false, true, 1.5f, 5.68f)
                verticalLineTo(8f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1.52f)
                curveToRelative(0.26f, -2.8f, 2.61f, -5f, 5.48f, -5f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.87f, 1.29f)
                close()
                moveTo(4f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(4.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(4.5f)
                close()
                moveTo(2.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(15f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveTo(12.5f, 9f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(1.8f)
                lineToRelative(-0.35f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.85f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.85f)
                lineToRelative(-0.35f, -0.36f)
                verticalLineTo(9f)
                close()
                moveToRelative(-3.41f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.82f, 0f)
                horizontalLineTo(9.1f)
                close()
            }
        }.build()
        return _ChannelAlert16!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelAlert16: ImageVector? = null
