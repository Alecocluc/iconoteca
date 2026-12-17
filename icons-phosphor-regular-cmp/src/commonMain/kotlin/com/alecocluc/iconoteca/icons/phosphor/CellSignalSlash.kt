package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.CellSignalSlash: ImageVector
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
                moveTo(88f, 152f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(40f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                arcTo(8f, 8f, 0f, false, false, 40f, 184f)
                close()
                moveToRelative(173.92f, 26.62f)
                lineToRelative(-160f, -176f)
                arcTo(8f, 8f, 0f, true, false, 42.08f, 45.38f)
                lineTo(112f, 122.29f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(139.89f)
                lineToRelative(24f, 26.4f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(183.89f)
                lineToRelative(34.08f, 37.49f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveToRelative(-53.92f, -87f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(43.63f)
                arcTo(8f, 8f, 0f, false, false, 160f, 123.63f)
                close()
                moveToRelative(40f, 44f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(159.63f)
                arcTo(8f, 8f, 0f, false, false, 200f, 167.63f)
                close()
            }
        }.build()
        return _CellSignalSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalSlash: ImageVector? = null
