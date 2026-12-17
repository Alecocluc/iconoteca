package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CellSignalFull: ImageVector
    get() {
        if (_CellSignalFull != null) {
            return _CellSignalFull!!
        }
        _CellSignalFull = ImageVector.Builder(
            name = "CellSignalFull",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 72f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(28f, -52f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 200f, 20f)
                close()
                moveToRelative(-80f, 80f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(112f)
                arcTo(12f, 12f, 0f, false, false, 120f, 100f)
                close()
                moveTo(80f, 140f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(152f)
                arcTo(12f, 12f, 0f, false, false, 80f, 140f)
                close()
                moveTo(40f, 180f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-8f)
                arcTo(12f, 12f, 0f, false, false, 40f, 180f)
                close()
            }
        }.build()
        return _CellSignalFull!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalFull: ImageVector? = null
