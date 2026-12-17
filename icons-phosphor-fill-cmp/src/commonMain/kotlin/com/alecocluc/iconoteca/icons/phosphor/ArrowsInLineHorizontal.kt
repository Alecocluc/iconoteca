package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsInLineHorizontal: ImageVector
    get() {
        if (_ArrowsInLineHorizontal != null) {
            return _ArrowsInLineHorizontal!!
        }
        _ArrowsInLineHorizontal = ImageVector.Builder(
            name = "ArrowsInLineHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(101.66f, 122.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 56f, 160f)
                verticalLineTo(136f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(56f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                close()
                moveTo(240f, 120f)
                horizontalLineTo(200f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 200f, 160f)
                verticalLineTo(136f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(128f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 128f, 32f)
                close()
            }
        }.build()
        return _ArrowsInLineHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInLineHorizontal: ImageVector? = null
