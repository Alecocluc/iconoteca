package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NotePencil: ImageVector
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
                moveTo(228.24f, 59.76f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineToRelative(-96f, 96f)
                arcTo(6f, 6f, 0f, false, false, 90f, 128f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 4.24f, -1.76f)
                lineToRelative(96f, -96f)
                arcTo(6f, 6f, 0f, false, false, 228.24f, 59.76f)
                close()
                moveTo(125.51f, 154f)
                horizontalLineTo(102f)
                verticalLineTo(130.49f)
                lineToRelative(66f, -66f)
                lineTo(191.51f, 88f)
                close()
                moveTo(200f, 79.51f)
                lineTo(176.49f, 56f)
                lineTo(192f, 40.49f)
                lineTo(215.51f, 64f)
                close()
                moveTo(222f, 120f)
                verticalLineToRelative(88f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 48f, 34f)
                horizontalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _NotePencil!!
    }

@Suppress("ObjectPropertyName")
private var _NotePencil: ImageVector? = null
