package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Dna: ImageVector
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
                moveTo(198f, 204.5f)
                verticalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(204.5f)
                arcToRelative(65.64f, 65.64f, 0f, false, false, -36.48f, -59f)
                lineToRelative(-48.4f, -24.2f)
                arcTo(77.57f, 77.57f, 0f, false, true, 58f, 51.5f)
                verticalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineTo(51.5f)
                arcToRelative(65.64f, 65.64f, 0f, false, false, 36.48f, 59f)
                lineToRelative(48.4f, 24.2f)
                arcTo(77.57f, 77.57f, 0f, false, true, 198f, 204.5f)
                close()
                moveTo(160f, 202f)
                horizontalLineTo(70.05f)
                arcTo(66f, 66f, 0f, false, true, 74f, 182f)
                horizontalLineToRelative(74.13f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(79.77f)
                arcToRelative(65.85f, 65.85f, 0f, false, true, 17.16f, -18.7f)
                arcToRelative(6f, 6f, 0f, false, false, -7.1f, -9.67f)
                arcTo(78.27f, 78.27f, 0f, false, false, 58f, 204.5f)
                verticalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(214f)
                horizontalLineToRelative(90f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(192f, 18f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(42f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(186f)
                arcTo(66f, 66f, 0f, false, true, 182f, 74f)
                horizontalLineTo(107.89f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                horizontalLineToRelative(68.34f)
                arcToRelative(65.85f, 65.85f, 0f, false, true, -17.16f, 18.7f)
                arcToRelative(6f, 6f, 0f, false, false, 7.1f, 9.67f)
                arcTo(78.27f, 78.27f, 0f, false, false, 198f, 51.5f)
                verticalLineTo(24f)
                arcTo(6f, 6f, 0f, false, false, 192f, 18f)
                close()
            }
        }.build()
        return _Dna!!
    }

@Suppress("ObjectPropertyName")
private var _Dna: ImageVector? = null
