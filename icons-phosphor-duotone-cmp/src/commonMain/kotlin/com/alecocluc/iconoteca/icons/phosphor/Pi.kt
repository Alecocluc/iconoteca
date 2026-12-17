package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Pi: ImageVector
    get() {
        if (_Pi != null) {
            return _Pi!!
        }
        _Pi = ImageVector.Builder(
            name = "Pi",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(196f, 200f)
                horizontalLineTo(88f)
                verticalLineTo(64f)
                horizontalLineToRelative(80f)
                verticalLineTo(172f)
                arcTo(28f, 28f, 0f, false, false, 196f, 200f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 172f)
                arcToRelative(36f, 36f, 0f, false, true, -72f, 0f)
                verticalLineTo(72f)
                horizontalLineTo(96f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(72f)
                horizontalLineTo(72f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, 40f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcTo(56.06f, 56.06f, 0f, false, true, 72f, 56f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(176f)
                verticalLineTo(172f)
                arcToRelative(20f, 20f, 0f, false, false, 40f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _Pi!!
    }

@Suppress("ObjectPropertyName")
private var _Pi: ImageVector? = null
