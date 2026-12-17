package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CellSignalHigh: ImageVector
    get() {
        if (_CellSignalHigh != null) {
            return _CellSignalHigh!!
        }
        _CellSignalHigh = ImageVector.Builder(
            name = "CellSignalHigh",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 60.7f)
                verticalLineTo(208f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                close()
            }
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
                moveTo(152f, 80f)
                verticalLineTo(200f)
                horizontalLineTo(32f)
                close()
                moveToRelative(40f, 120f)
                horizontalLineTo(168f)
                verticalLineTo(64f)
                lineToRelative(24f, -24f)
                close()
            }
        }.build()
        return _CellSignalHigh!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalHigh: ImageVector? = null
