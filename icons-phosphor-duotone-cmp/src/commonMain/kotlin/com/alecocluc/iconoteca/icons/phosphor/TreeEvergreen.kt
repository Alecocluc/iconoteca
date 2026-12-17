package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.TreeEvergreen: ImageVector
    get() {
        if (_TreeEvergreen != null) {
            return _TreeEvergreen!!
        }
        _TreeEvergreen = ImageVector.Builder(
            name = "TreeEvergreen",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(32f, 192f)
                lineToRelative(56f, -72f)
                horizontalLineTo(48f)
                lineTo(128f, 16f)
                lineToRelative(80f, 104f)
                horizontalLineTo(168f)
                lineToRelative(56f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230.31f, 187.09f)
                lineTo(184.36f, 128f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 6.34f, -12.88f)
                lineToRelative(-80f, -104f)
                arcToRelative(8f, 8f, 0f, false, false, -12.68f, 0f)
                lineToRelative(-80f, 104f)
                arcTo(8f, 8f, 0f, false, false, 48f, 128f)
                horizontalLineTo(71.64f)
                lineTo(25.69f, 187.09f)
                arcTo(8f, 8f, 0f, false, false, 32f, 200f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(200f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 6.31f, -12.91f)
                close()
                moveTo(48.36f, 184f)
                lineToRelative(46f, -59.09f)
                arcTo(8f, 8f, 0f, false, false, 88f, 112f)
                horizontalLineTo(64.25f)
                lineTo(128f, 29.12f)
                lineTo(191.75f, 112f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -6.31f, 12.91f)
                lineTo(207.64f, 184f)
                close()
            }
        }.build()
        return _TreeEvergreen!!
    }

@Suppress("ObjectPropertyName")
private var _TreeEvergreen: ImageVector? = null
