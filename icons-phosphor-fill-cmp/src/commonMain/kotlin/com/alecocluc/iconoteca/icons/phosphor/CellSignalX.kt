package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CellSignalX: ImageVector
    get() {
        if (_CellSignalX != null) {
            return _CellSignalX!!
        }
        _CellSignalX = ImageVector.Builder(
            name = "CellSignalX",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(147.21f, 173.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineTo(143f, 183f)
                arcToRelative(24f, 24f, 0f, false, false, -4.66f, 27.31f)
                arcToRelative(4f, 4f, 0f, false, true, -3.64f, 5.66f)
                horizontalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, true, -15.06f, -10.59f)
                arcToRelative(16.38f, 16.38f, 0f, false, true, 4.07f, -17f)
                lineTo(180.68f, 28.69f)
                arcToRelative(16f, 16f, 0f, false, true, 18.13f, -3.16f)
                arcTo(16.41f, 16.41f, 0f, false, true, 208f, 40.46f)
                verticalLineToRelative(83.83f)
                arcToRelative(4f, 4f, 0f, false, true, -3.46f, 4f)
                arcTo(23.92f, 23.92f, 0f, false, false, 191f, 135f)
                lineToRelative(-4.2f, 4.2f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineTo(177f, 135f)
                arcToRelative(24f, 24f, 0f, false, false, -33.62f, -0.33f)
                curveToRelative(-9.69f, 9.33f, -9.46f, 25.14f, 0f, 34.65f)
                close()
                moveToRelative(48.1f, 2.83f)
                lineToRelative(18.35f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.31f)
                lineTo(184f, 164.68f)
                lineToRelative(-18.35f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.31f, 11.31f)
                lineTo(172.68f, 176f)
                lineToRelative(-18.35f, 18.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.31f, 11.32f)
                lineTo(184f, 187.31f)
                lineToRelative(18.35f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
            }
        }.build()
        return _CellSignalX!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalX: ImageVector? = null
