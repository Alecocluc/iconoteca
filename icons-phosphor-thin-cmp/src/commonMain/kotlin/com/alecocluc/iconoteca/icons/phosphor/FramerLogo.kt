package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FramerLogo: ImageVector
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
                moveTo(204f, 96f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -2.66f, 7f)
                lineToRelative(64.14f, 57f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 1.17f, 2.83f)
                lineToRelative(72f, 72f)
                arcTo(4f, 4f, 0f, false, false, 132f, 232f)
                verticalLineTo(164f)
                horizontalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, false, 2.66f, -7f)
                lineToRelative(-64.14f, -57f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, false, 204f, 96f)
                close()
                moveToRelative(-14.52f, 60f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(62.34f)
                lineToRelative(-64f, -64f)
                verticalLineTo(100f)
                horizontalLineToRelative(66.48f)
                close()
                moveTo(196f, 92f)
                horizontalLineTo(129.52f)
                lineToRelative(-63f, -56f)
                horizontalLineTo(196f)
                close()
            }
        }.build()
        return _FramerLogo!!
    }

@Suppress("ObjectPropertyName")
private var _FramerLogo: ImageVector? = null
