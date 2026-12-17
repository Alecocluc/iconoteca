package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CellSignalX: ImageVector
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
                moveTo(212.24f, 195.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(184f, 184.48f)
                lineToRelative(-19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineTo(175.52f, 176f)
                lineToRelative(-19.76f, -19.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, -8.48f)
                lineTo(184f, 167.52f)
                lineToRelative(19.76f, -19.76f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(192.48f, 176f)
                close()
                moveTo(160f, 126f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(48f)
                arcTo(6f, 6f, 0f, false, false, 160f, 126f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(88f)
                arcTo(6f, 6f, 0f, false, false, 200f, 126f)
                close()
                moveToRelative(-80f, -20f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(88f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(112f)
                arcTo(6f, 6f, 0f, false, false, 120f, 106f)
                close()
                moveTo(80f, 146f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(152f)
                arcTo(6f, 6f, 0f, false, false, 80f, 146f)
                close()
                moveTo(40f, 186f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-8f)
                arcTo(6f, 6f, 0f, false, false, 40f, 186f)
                close()
            }
        }.build()
        return _CellSignalX!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalX: ImageVector? = null
