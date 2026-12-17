package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsInLineVertical: ImageVector
    get() {
        if (_ArrowsInLineVertical != null) {
            return _ArrowsInLineVertical!!
        }
        _ArrowsInLineVertical = ImageVector.Builder(
            name = "ArrowsInLineVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(90.34f, 69.66f)
                arcTo(8f, 8f, 0f, false, true, 96f, 56f)
                horizontalLineToRelative(24f)
                verticalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(56f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 5.66f, 13.66f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveToRelative(43.32f, 84.68f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 96f, 200f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(200f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(216f, 120f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _ArrowsInLineVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInLineVertical: ImageVector? = null
