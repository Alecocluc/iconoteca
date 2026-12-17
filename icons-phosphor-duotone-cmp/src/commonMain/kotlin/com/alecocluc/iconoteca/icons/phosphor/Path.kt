package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Path: ImageVector
    get() {
        if (_Path != null) {
            return _Path!!
        }
        _Path = ImageVector.Builder(
            name = "Path",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 200f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 224f, 200f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 168f)
                arcToRelative(32.06f, 32.06f, 0f, false, false, -31f, 24f)
                horizontalLineTo(72f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, -64f)
                horizontalLineToRelative(96f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, -80f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(96f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                horizontalLineTo(72f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, 96f)
                horizontalLineToRelative(97f)
                arcToRelative(32f, 32f, 0f, true, false, 31f, -40f)
                close()
                moveToRelative(0f, 48f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 200f, 216f)
                close()
            }
        }.build()
        return _Path!!
    }

@Suppress("ObjectPropertyName")
private var _Path: ImageVector? = null
