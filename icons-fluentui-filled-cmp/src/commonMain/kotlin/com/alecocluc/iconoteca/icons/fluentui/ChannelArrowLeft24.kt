package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChannelArrowLeft24: ImageVector
    get() {
        if (_ChannelArrowLeft24 != null) {
            return _ChannelArrowLeft24!!
        }
        _ChannelArrowLeft24 = ImageVector.Builder(
            name = "ChannelArrowLeft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0.25f, -9f)
                arcTo(3.25f, 3.25f, 0f, false, true, 21f, 6.07f)
                verticalLineTo(12.02f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -8.2f, 0.98f)
                horizontalLineTo(8.76f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.49f)
                horizontalLineToRelative(3.08f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, 0.3f, 6.5f)
                horizontalLineTo(6.24f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 17.75f)
                verticalLineTo(9.37f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0.22f, -4.3f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6.05f, 3f)
                lineToRelative(0.2f, -0.01f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-1.03f, 11.59f)
                lineToRelative(-0.07f, 0.06f)
                lineToRelative(-2.52f, 2.51f)
                lineToRelative(-0.04f, 0.05f)
                lineToRelative(-0.04f, 0.08f)
                lineToRelative(-0.02f, 0.06f)
                lineToRelative(-0.02f, 0.08f)
                verticalLineToRelative(0.11f)
                lineToRelative(0.01f, 0.09f)
                lineToRelative(0.03f, 0.08f)
                lineToRelative(0.03f, 0.06f)
                lineToRelative(0.05f, 0.07f)
                lineToRelative(2.52f, 2.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.77f, -0.63f)
                lineToRelative(-0.06f, -0.07f)
                lineTo(15.7f, 18f)
                horizontalLineToRelative(4.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.41f)
                verticalLineToRelative(-0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.41f, -0.5f)
                horizontalLineToRelative(-4.88f)
                lineToRelative(1.65f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.05f, -0.63f)
                lineToRelative(-0.05f, -0.07f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.06f)
                close()
                moveToRelative(-1.47f, -5.1f)
                horizontalLineToRelative(-6.5f)
                lineToRelative(-0.1f, 0.01f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.49f)
                horizontalLineTo(15.35f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, -1.5f)
                close()
                moveTo(3.75f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _ChannelArrowLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _ChannelArrowLeft24: ImageVector? = null
