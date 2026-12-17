package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChatArrowBackDown48: ImageVector
    get() {
        if (_ChatArrowBackDown48 != null) {
            return _ChatArrowBackDown48!!
        }
        _ChatArrowBackDown48 = ImageVector.Builder(
            name = "ChatArrowBackDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 6.5f)
                arcTo(17.5f, 17.5f, 0f, false, false, 8.84f, 32.74f)
                curveToRelative(0.17f, 0.3f, 0.21f, 0.65f, 0.12f, 0.97f)
                lineToRelative(-2.12f, 7.44f)
                lineToRelative(7.44f, -2.11f)
                curveToRelative(0.33f, -0.1f, 0.68f, -0.05f, 0.97f, 0.12f)
                arcToRelative(17.4f, 17.4f, 0f, false, false, 8.12f, 2.33f)
                curveToRelative(0.64f, 0.9f, 1.4f, 1.73f, 2.25f, 2.45f)
                arcToRelative(19.92f, 19.92f, 0f, false, true, -11.15f, -2.35f)
                lineToRelative(-8.24f, 2.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.16f, -2.16f)
                lineToRelative(2.34f, -8.24f)
                arcToRelative(20f, 20f, 0f, true, true, 37.52f, -7.91f)
                curveToRelative(-0.71f, -0.85f, -1.53f, -1.6f, -2.44f, -2.25f)
                arcTo(17.5f, 17.5f, 0f, false, false, 24f, 6.5f)
                close()
                moveTo(45f, 34f)
                arcToRelative(11f, 11f, 0f, true, false, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, false, 22f, 0f)
                close()
                moveToRelative(-14.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.4f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineTo(29.42f, 34f)
                horizontalLineTo(35f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(-5.59f)
                lineToRelative(1.3f, 1.3f)
                close()
            }
        }.build()
        return _ChatArrowBackDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowBackDown48: ImageVector? = null
