package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FramerLogo: ImageVector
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
                moveTo(200f, 104f)
                horizontalLineTo(149f)
                lineToRelative(56.27f, 50f)
                arcTo(8f, 8f, 0f, false, true, 200f, 168f)
                horizontalLineTo(136f)
                verticalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-72f, -72f)
                arcTo(8f, 8f, 0f, false, true, 48f, 160f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(51f)
                lineTo(50.69f, 38f)
                arcTo(8f, 8f, 0f, false, true, 56f, 24f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 200f, 104f)
                close()
            }
        }.build()
        return _FramerLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FramerLogo: ImageVector? = null
