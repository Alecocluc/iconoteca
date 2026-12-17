package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsOutLineHorizontal: ImageVector
    get() {
        if (_ArrowsOutLineHorizontal != null) {
            return _ArrowsOutLineHorizontal!!
        }
        _ArrowsOutLineHorizontal = ImageVector.Builder(
            name = "ArrowsOutLineHorizontal",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, true, 56f, 96f)
                verticalLineToRelative(24f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 104f, 128f)
                close()
                moveToRelative(141.66f, -5.66f)
                lineToRelative(-32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 200f, 96f)
                verticalLineToRelative(24f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 245.66f, 122.34f)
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
        return _ArrowsOutLineHorizontal!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutLineHorizontal: ImageVector? = null
