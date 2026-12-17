package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FramerLogo: ImageVector
    get() {
        if (_FramerLogo != null) {
            return _FramerLogo!!
        }
        _FramerLogo = ImageVector.Builder(
            name = "FramerLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(206f, 96f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -4f, 10.48f)
                lineTo(112.22f, 90f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 1.76f, 4.24f)
                lineToRelative(72f, 72f)
                arcTo(6f, 6f, 0f, false, false, 134f, 232f)
                verticalLineTo(166f)
                horizontalLineToRelative(66f)
                arcToRelative(6f, 6f, 0f, false, false, 4f, -10.48f)
                lineTo(143.78f, 102f)
                horizontalLineTo(200f)
                arcTo(6f, 6f, 0f, false, false, 206f, 96f)
                close()
                moveToRelative(-21.78f, 58f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(57.51f)
                lineToRelative(-60f, -60f)
                verticalLineTo(102f)
                horizontalLineToRelative(63.72f)
                close()
                moveTo(194f, 90f)
                horizontalLineTo(130.28f)
                lineTo(71.78f, 38f)
                horizontalLineTo(194f)
                close()
            }
        }.build()
        return _FramerLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FramerLogo: ImageVector? = null
