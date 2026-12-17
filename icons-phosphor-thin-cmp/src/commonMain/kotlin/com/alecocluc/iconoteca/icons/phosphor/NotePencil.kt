package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NotePencil: ImageVector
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
                moveTo(226.83f, 61.17f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-96f, 96f)
                arcTo(4f, 4f, 0f, false, false, 92f, 128f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -1.17f)
                lineToRelative(96f, -96f)
                arcTo(4f, 4f, 0f, false, false, 226.83f, 61.17f)
                close()
                moveTo(126.34f, 156f)
                horizontalLineTo(100f)
                verticalLineTo(129.66f)
                lineToRelative(68f, -68f)
                lineTo(194.34f, 88f)
                close()
                moveTo(200f, 82.34f)
                lineTo(173.66f, 56f)
                lineTo(192f, 37.66f)
                lineTo(218.34f, 64f)
                close()
                moveTo(220f, 120f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 48f, 36f)
                horizontalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _NotePencil!!
    }

@Suppress("ObjectPropertyName")
private var _NotePencil: ImageVector? = null
