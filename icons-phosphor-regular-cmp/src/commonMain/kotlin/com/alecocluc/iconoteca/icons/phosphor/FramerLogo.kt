package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.FramerLogo: ImageVector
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
                moveTo(208f, 96f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -5.31f, 14f)
                lineTo(107f, 88f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 2.34f, 5.66f)
                lineToRelative(72f, 72f)
                arcTo(8f, 8f, 0f, false, false, 136f, 232f)
                verticalLineTo(168f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, false, 5.31f, -14f)
                lineTo(149f, 104f)
                horizontalLineToRelative(51f)
                arcTo(8f, 8f, 0f, false, false, 208f, 96f)
                close()
                moveToRelative(-29f, 56f)
                horizontalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(52.69f)
                lineToRelative(-56f, -56f)
                verticalLineTo(104f)
                horizontalLineToRelative(61f)
                close()
                moveToRelative(13f, -64f)
                horizontalLineTo(131f)
                lineTo(77f, 40f)
                horizontalLineTo(192f)
                close()
            }
        }.build()
        return _FramerLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FramerLogo: ImageVector? = null
