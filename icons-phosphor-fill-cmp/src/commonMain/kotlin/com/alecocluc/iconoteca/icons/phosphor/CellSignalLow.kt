package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CellSignalLow: ImageVector
    get() {
        if (_CellSignalLow != null) {
            return _CellSignalLow!!
        }
        _CellSignalLow = ImageVector.Builder(
            name = "CellSignalLow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.12f, 25.23f)
                arcToRelative(16f, 16f, 0f, false, false, -17.44f, 3.46f)
                lineToRelative(-160f, 160f)
                arcTo(16f, 16f, 0f, false, false, 32f, 216f)
                horizontalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(15.94f, 15.94f, 0f, false, false, 198.12f, 25.23f)
                close()
                moveTo(192f, 200f)
                horizontalLineTo(88f)
                verticalLineTo(144f)
                lineTo(192f, 40f)
                close()
            }
        }.build()
        return _CellSignalLow!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalLow: ImageVector? = null
