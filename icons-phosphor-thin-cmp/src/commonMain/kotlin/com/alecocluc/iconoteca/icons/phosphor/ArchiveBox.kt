package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArchiveBox: ImageVector
    get() {
        if (_ArchiveBox != null) {
            return _ArchiveBox!!
        }
        _ArchiveBox = ImageVector.Builder(
            name = "ArchiveBox",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(219.58f, 70.21f)
                lineToRelative(-16f, -32f)
                arcTo(4f, 4f, 0f, false, false, 200f, 36f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -3.58f, 2.21f)
                lineToRelative(-16f, 32f)
                arcTo(4f, 4f, 0f, false, false, 36f, 72f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(72f)
                arcTo(4f, 4f, 0f, false, false, 219.58f, 70.21f)
                close()
                moveTo(58.47f, 44f)
                horizontalLineTo(197.53f)
                lineToRelative(12f, 24f)
                horizontalLineTo(46.47f)
                close()
                moveTo(208f, 212f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(76f)
                horizontalLineTo(212f)
                verticalLineTo(208f)
                arcTo(4f, 4f, 0f, false, true, 208f, 212f)
                close()
                moveToRelative(-45.17f, -62.83f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(124f, 174.34f)
                verticalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(70.34f)
                lineToRelative(25.17f, -25.17f)
                arcTo(4f, 4f, 0f, false, true, 162.83f, 149.17f)
                close()
            }
        }.build()
        return _ArchiveBox!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveBox: ImageVector? = null
