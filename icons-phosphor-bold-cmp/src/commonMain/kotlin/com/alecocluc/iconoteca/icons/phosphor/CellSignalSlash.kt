package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CellSignalSlash: ImageVector
    get() {
        if (_CellSignalSlash != null) {
            return _CellSignalSlash!!
        }
        _CellSignalSlash = ImageVector.Builder(
            name = "CellSignalSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(92f, 152f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(40f, 180f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-8f)
                arcTo(12f, 12f, 0f, false, false, 40f, 180f)
                close()
                moveToRelative(176.88f, 27.93f)
                lineToRelative(-160f, -176f)
                arcTo(12f, 12f, 0f, true, false, 39.12f, 48.07f)
                lineTo(108f, 123.84f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(150.24f)
                lineToRelative(16f, 17.6f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-5.76f)
                lineToRelative(27.12f, 29.83f)
                arcToRelative(12f, 12f, 0f, false, false, 17.76f, -16.14f)
                close()
                moveTo(160f, 115.74f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(31.74f)
                arcTo(12f, 12f, 0f, false, false, 160f, 115.74f)
                close()
                moveToRelative(40f, 44f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(147.74f)
                arcTo(12f, 12f, 0f, false, false, 200f, 159.74f)
                close()
            }
        }.build()
        return _CellSignalSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalSlash: ImageVector? = null
