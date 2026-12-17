package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CellSignalX: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(200f, 40f)
                verticalLineTo(160f)
                lineToRelative(-45.66f, 45.66f)
                arcToRelative(8f, 8f, 0f, false, true, -5.65f, 2.34f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, -13.66f)
                lineToRelative(160f, -160f)
                arcTo(8f, 8f, 0f, false, true, 200f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 194.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(184f, 187.31f)
                lineToRelative(-18.35f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.31f, -11.32f)
                lineTo(172.68f, 176f)
                lineToRelative(-18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, -11.31f)
                lineTo(184f, 164.68f)
                lineToRelative(18.34f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.31f)
                lineTo(195.31f, 176f)
                close()
                moveTo(128f, 200f)
                horizontalLineTo(32f)
                lineTo(192f, 40f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, false, -27.31f, -11.32f)
                lineToRelative(-160f, 160f)
                arcTo(16f, 16f, 0f, false, false, 32f, 216f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _CellSignalX!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalX: ImageVector? = null
