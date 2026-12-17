package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArchiveBox: ImageVector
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
                moveTo(221.37f, 69.32f)
                lineToRelative(-16f, -32f)
                arcTo(6f, 6f, 0f, false, false, 200f, 34f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, -5.37f, 3.32f)
                lineToRelative(-16f, 32f)
                arcTo(6.07f, 6.07f, 0f, false, false, 34f, 72f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(72f)
                arcTo(6.07f, 6.07f, 0f, false, false, 221.37f, 69.32f)
                close()
                moveTo(59.71f, 46f)
                horizontalLineTo(196.29f)
                lineToRelative(10f, 20f)
                horizontalLineTo(49.71f)
                close()
                moveTo(208f, 210f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(78f)
                horizontalLineTo(210f)
                verticalLineTo(208f)
                arcTo(2f, 2f, 0f, false, true, 208f, 210f)
                close()
                moveToRelative(-43.76f, -62.24f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 8.48f)
                lineToRelative(-32f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(122f, 169.51f)
                verticalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(65.51f)
                lineToRelative(21.76f, -21.75f)
                arcTo(6f, 6f, 0f, false, true, 164.24f, 147.76f)
                close()
            }
        }.build()
        return _ArchiveBox!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveBox: ImageVector? = null
