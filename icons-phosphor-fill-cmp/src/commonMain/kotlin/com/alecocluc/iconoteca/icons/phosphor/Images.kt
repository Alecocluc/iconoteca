package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Images: ImageVector
    get() {
        if (_Images != null) {
            return _Images!!
        }
        _Images = ImageVector.Builder(
            name = "Images",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 40f)
                horizontalLineTo(72f)
                arcTo(16f, 16f, 0f, false, false, 56f, 56f)
                verticalLineTo(72f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 88f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(184f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 216f, 40f)
                close()
                moveTo(172f, 72f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 172f, 72f)
                close()
                moveToRelative(12f, 128f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                horizontalLineTo(56f)
                verticalLineToRelative(80f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(184f)
                close()
                moveToRelative(32f, -32f)
                horizontalLineTo(72f)
                verticalLineTo(132f)
                lineToRelative(36f, -36f)
                lineToRelative(49.66f, 49.66f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, 0f)
                lineTo(194.63f, 120f)
                lineTo(216f, 141.38f)
                verticalLineTo(168f)
                close()
            }
        }.build()
        return _Images!!
    }

@Suppress("ObjectPropertyName")
private var _Images: ImageVector? = null
