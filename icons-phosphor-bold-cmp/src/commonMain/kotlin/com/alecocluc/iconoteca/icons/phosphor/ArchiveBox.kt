package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArchiveBox: ImageVector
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
                moveTo(226.73f, 66.63f)
                lineToRelative(-16f, -32f)
                arcTo(12f, 12f, 0f, false, false, 200f, 28f)
                horizontalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -10.73f, 6.63f)
                lineToRelative(-16f, 32f)
                arcTo(12f, 12f, 0f, false, false, 28f, 72f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 226.73f, 66.63f)
                close()
                moveTo(192.58f, 52f)
                lineToRelative(6f, 12f)
                horizontalLineTo(57.42f)
                lineToRelative(6f, -12f)
                close()
                moveTo(52f, 204f)
                verticalLineTo(88f)
                horizontalLineTo(204f)
                verticalLineTo(204f)
                close()
                moveToRelative(116.49f, -64.49f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(116f, 151f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(39f)
                lineToRelative(11.51f, -11.52f)
                arcTo(12f, 12f, 0f, false, true, 168.49f, 139.51f)
                close()
            }
        }.build()
        return _ArchiveBox!!
    }

@Suppress("ObjectPropertyName")
private var _ArchiveBox: ImageVector? = null
