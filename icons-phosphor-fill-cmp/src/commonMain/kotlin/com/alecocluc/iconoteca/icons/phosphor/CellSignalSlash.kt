package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CellSignalSlash: ImageVector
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
                moveTo(213.38f, 221.92f)
                arcToRelative(8f, 8f, 0f, false, true, -11.3f, -0.54f)
                lineTo(197.19f, 216f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -11.32f, -27.32f)
                lineToRelative(79.45f, -79.44f)
                lineTo(42.07f, 45.38f)
                arcTo(8f, 8f, 0f, true, true, 53.91f, 34.61f)
                lineToRelative(160f, 176f)
                arcTo(8f, 8f, 0f, false, true, 213.38f, 221.92f)
                close()
                moveTo(194.08f, 165f)
                arcTo(8f, 8f, 0f, false, false, 208f, 159.63f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 180.69f, 28.7f)
                lineTo(128.18f, 81.2f)
                arcToRelative(8f, 8f, 0f, false, false, -0.26f, 11f)
                close()
            }
        }.build()
        return _CellSignalSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalSlash: ImageVector? = null
