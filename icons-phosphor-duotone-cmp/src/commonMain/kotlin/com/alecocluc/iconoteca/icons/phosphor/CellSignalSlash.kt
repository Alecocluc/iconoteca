package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CellSignalSlash: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 40f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(160f, -160f)
                arcTo(8f, 8f, 0f, false, true, 200f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.92f, 210.62f)
                lineToRelative(-160f, -176f)
                arcTo(8f, 8f, 0f, true, false, 42.07f, 45.38f)
                lineToRelative(58.07f, 63.86f)
                lineTo(20.69f, 188.68f)
                arcTo(16f, 16f, 0f, false, false, 32f, 216f)
                horizontalLineTo(192f)
                arcToRelative(16.13f, 16.13f, 0f, false, false, 4.56f, -0.68f)
                lineToRelative(5.52f, 6.06f)
                arcToRelative(8f, 8f, 0f, true, false, 11.84f, -10.76f)
                close()
                moveTo(32f, 200f)
                lineToRelative(78.9f, -78.89f)
                lineTo(182.64f, 200f)
                close()
                moveTo(128.18f, 92.51f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.31f)
                lineToRelative(52.51f, -52.5f)
                arcTo(16f, 16f, 0f, false, true, 208f, 40f)
                verticalLineTo(159.63f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(40f)
                lineTo(139.5f, 92.51f)
                arcTo(8f, 8f, 0f, false, true, 128.18f, 92.51f)
                close()
            }
        }.build()
        return _CellSignalSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalSlash: ImageVector? = null
