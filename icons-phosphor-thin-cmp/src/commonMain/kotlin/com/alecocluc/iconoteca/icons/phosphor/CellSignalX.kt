package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CellSignalX: ImageVector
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
                moveTo(210.83f, 197.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 5.66f)
                lineTo(184f, 181.66f)
                lineToRelative(-21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(178.34f, 176f)
                lineToRelative(-21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(184f, 170.34f)
                lineToRelative(21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineTo(189.66f, 176f)
                close()
                moveTo(160f, 124f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(48f)
                arcTo(4f, 4f, 0f, false, false, 160f, 124f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(88f)
                arcTo(4f, 4f, 0f, false, false, 200f, 124f)
                close()
                moveToRelative(-80f, -16f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(112f)
                arcTo(4f, 4f, 0f, false, false, 120f, 108f)
                close()
                moveTo(80f, 148f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(152f)
                arcTo(4f, 4f, 0f, false, false, 80f, 148f)
                close()
                moveTo(40f, 188f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-8f)
                arcTo(4f, 4f, 0f, false, false, 40f, 188f)
                close()
            }
        }.build()
        return _CellSignalX!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalX: ImageVector? = null
