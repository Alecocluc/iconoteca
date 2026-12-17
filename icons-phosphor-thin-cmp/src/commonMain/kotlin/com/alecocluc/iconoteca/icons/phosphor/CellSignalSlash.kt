package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CellSignalSlash: ImageVector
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
                moveTo(84f, 152f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(40f, 188f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(8f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-8f)
                arcTo(4f, 4f, 0f, false, false, 40f, 188f)
                close()
                moveToRelative(171f, 25.31f)
                lineTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineToRelative(71f, 78.06f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(129.55f)
                lineToRelative(32f, 35.2f)
                verticalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(173.55f)
                lineToRelative(41f, 45.14f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveToRelative(-51f, -93.68f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(43.63f)
                arcTo(4f, 4f, 0f, false, false, 160f, 119.63f)
                close()
                moveToRelative(40f, 44f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(159.63f)
                arcTo(4f, 4f, 0f, false, false, 200f, 163.63f)
                close()
            }
        }.build()
        return _CellSignalSlash!!
    }

@Suppress("ObjectPropertyName")
private var _CellSignalSlash: ImageVector? = null
