package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.FileMagnifyingGlass: ImageVector
    get() {
        if (_FileMagnifyingGlass != null) {
            return _FileMagnifyingGlass!!
        }
        _FileMagnifyingGlass = ImageVector.Builder(
            name = "FileMagnifyingGlass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 148f)
                arcToRelative(20f, 20f, 0f, true, true, -20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 144f, 148f)
                close()
                moveToRelative(72f, -60f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 2.34f)
                lineToRelative(56f, 56f)
                arcTo(8f, 8f, 0f, false, true, 216f, 88f)
                close()
                moveToRelative(-50.34f, 90.34f)
                lineToRelative(-11.2f, -11.19f)
                arcToRelative(36.05f, 36.05f, 0f, true, false, -11.31f, 11.31f)
                lineToRelative(11.19f, 11.2f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(196f, 88f)
                lineTo(152f, 44f)
                verticalLineTo(88f)
                close()
            }
        }.build()
        return _FileMagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _FileMagnifyingGlass: ImageVector? = null
