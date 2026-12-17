package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Dna: ImageVector
    get() {
        if (_Dna != null) {
            return _Dna!!
        }
        _Dna = ImageVector.Builder(
            name = "Dna",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(196f, 204.5f)
                verticalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(204.5f)
                arcToRelative(67.62f, 67.62f, 0f, false, false, -37.59f, -60.82f)
                lineTo(102f, 119.48f)
                arcToRelative(75.6f, 75.6f, 0f, false, true, -42f, -68f)
                verticalLineTo(24f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(51.5f)
                arcToRelative(67.62f, 67.62f, 0f, false, false, 37.59f, 60.82f)
                lineToRelative(48.4f, 24.2f)
                arcTo(75.6f, 75.6f, 0f, false, true, 196f, 204.5f)
                close()
                moveToRelative(-36f, -0.5f)
                horizontalLineTo(68f)
                arcToRelative(67.74f, 67.74f, 0f, false, true, 4.59f, -24f)
                horizontalLineToRelative(75.51f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(76.3f)
                arcToRelative(67.91f, 67.91f, 0f, false, true, 19.45f, -22.31f)
                arcTo(4f, 4f, 0f, false, false, 91f, 143.24f)
                arcTo(76.26f, 76.26f, 0f, false, false, 60f, 204.5f)
                verticalLineTo(232f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(212f)
                horizontalLineToRelative(92f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(192f, 20f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(44f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(92f)
                arcToRelative(67.74f, 67.74f, 0f, false, true, -4.59f, 24f)
                horizontalLineTo(107.89f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                horizontalLineTo(179.7f)
                arcToRelative(67.91f, 67.91f, 0f, false, true, -19.45f, 22.31f)
                arcToRelative(4f, 4f, 0f, false, false, 4.74f, 6.45f)
                arcTo(76.26f, 76.26f, 0f, false, false, 196f, 51.5f)
                verticalLineTo(24f)
                arcTo(4f, 4f, 0f, false, false, 192f, 20f)
                close()
            }
        }.build()
        return _Dna!!
    }

@Suppress("ObjectPropertyName")
private var _Dna: ImageVector? = null
