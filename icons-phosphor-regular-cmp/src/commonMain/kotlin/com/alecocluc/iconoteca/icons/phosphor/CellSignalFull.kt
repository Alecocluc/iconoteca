package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.CellSignalFull: ImageVector
    get() {
        if (_CellSignalFull != null) {
            return _CellSignalFull!!
        }
        _CellSignalFull = ImageVector.Builder(
            name = "CellSignalFull",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 72f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(32f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, false, 200f, 24f)
                close()
                moveToRelative(-80f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(112f)
                arcTo(8f, 8f, 0f, false, false, 120f, 104f)
                close()
                moveTo(80f, 144f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 80f, 144f)
                close()
                moveTo(40f, 184f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                arcTo(8f, 8f, 0f, false, false, 40f, 184f)
                close()
            }
        }.build()
        return _CellSignalFull!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalFull: ImageVector? = null
