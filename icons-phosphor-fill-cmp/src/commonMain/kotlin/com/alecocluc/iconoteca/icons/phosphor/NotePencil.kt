package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NotePencil: ImageVector
    get() {
        if (_NotePencil != null) {
            return _NotePencil!!
        }
        _NotePencil = ImageVector.Builder(
            name = "NotePencil",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 120f)
                verticalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(48f)
                verticalLineTo(208f)
                horizontalLineTo(208f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(5.66f, -50.34f)
                lineToRelative(-96f, 96f)
                arcTo(8f, 8f, 0f, false, true, 128f, 168f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, true, 2.34f, -5.66f)
                lineToRelative(96f, -96f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 229.66f, 69.66f)
                close()
                moveToRelative(-17f, -5.66f)
                lineTo(192f, 43.31f)
                lineTo(179.31f, 56f)
                lineTo(200f, 76.69f)
                close()
            }
        }.build()
        return _NotePencil!!
    }

@Suppress("ObjectPropertyName")
private var _NotePencil: ImageVector? = null
