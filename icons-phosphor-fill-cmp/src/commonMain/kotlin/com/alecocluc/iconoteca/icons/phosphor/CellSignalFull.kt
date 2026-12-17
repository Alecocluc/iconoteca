package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CellSignalFull: ImageVector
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
                moveTo(208f, 40f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(32f)
                arcTo(16f, 16f, 0f, false, true, 20.7f, 188.68f)
                lineToRelative(160f, -160f)
                arcTo(16f, 16f, 0f, false, true, 208f, 40f)
                close()
            }
        }.build()
        return _CellSignalFull!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalFull: ImageVector? = null
