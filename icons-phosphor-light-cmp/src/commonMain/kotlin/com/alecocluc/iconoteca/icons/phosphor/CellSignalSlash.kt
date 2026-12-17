package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CellSignalSlash: ImageVector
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
                moveTo(86f, 152f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(40f, 186f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-8f)
                arcTo(6f, 6f, 0f, false, false, 40f, 186f)
                close()
                moveToRelative(172.44f, 26f)
                lineTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineTo(114f, 121.52f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(134.72f)
                lineToRelative(28f, 30.8f)
                verticalLineTo(200f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(178.72f)
                lineTo(203.56f, 220f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
                moveTo(160f, 121.63f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(43.63f)
                arcTo(6f, 6f, 0f, false, false, 160f, 121.63f)
                close()
                moveToRelative(40f, 44f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(159.63f)
                arcTo(6f, 6f, 0f, false, false, 200f, 165.63f)
                close()
            }
        }.build()
        return _CellSignalSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalSlash: ImageVector? = null
