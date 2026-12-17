package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.CellSignalX: ImageVector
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
                moveTo(213.66f, 194.34f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 11.32f)
                lineTo(184f, 187.31f)
                lineToRelative(-18.34f, 18.35f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(172.69f, 176f)
                lineToRelative(-18.35f, -18.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(184f, 164.69f)
                lineToRelative(18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(195.31f, 176f)
                close()
                moveTo(160f, 128f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, false, 160f, 128f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(88f)
                arcTo(8f, 8f, 0f, false, false, 200f, 128f)
                close()
                moveToRelative(-80f, -24f)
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
        return _CellSignalX!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalX: ImageVector? = null
