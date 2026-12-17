package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowsIn: ImageVector
    get() {
        if (_ArrowsIn != null) {
            return _ArrowsIn!!
        }
        _ArrowsIn = ImageVector.Builder(
            name = "ArrowsIn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 104f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 13.66f, -5.66f)
                lineTo(172f, 72.69f)
                lineToRelative(30.34f, -30.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(183.31f, 84f)
                lineToRelative(14.35f, 14.34f)
                arcTo(8f, 8f, 0f, false, true, 192f, 112f)
                horizontalLineTo(152f)
                arcTo(8f, 8f, 0f, false, true, 144f, 104f)
                close()
                moveToRelative(-40f, 40f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(72.69f, 172f)
                lineTo(42.34f, 202.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(84f, 183.31f)
                lineToRelative(14.34f, 14.35f)
                arcTo(8f, 8f, 0f, false, false, 112f, 192f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 104f, 144f)
                close()
                moveToRelative(3.06f, -87.39f)
                arcToRelative(8f, 8f, 0f, false, false, -8.72f, 1.73f)
                lineTo(84f, 72.69f)
                lineTo(53.66f, 42.34f)
                arcTo(8f, 8f, 0f, false, false, 42.34f, 53.66f)
                lineTo(72.69f, 84f)
                lineTo(58.34f, 98.34f)
                arcTo(8f, 8f, 0f, false, false, 64f, 112f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 107.06f, 56.61f)
                close()
                moveTo(183.31f, 172f)
                lineToRelative(14.35f, -14.34f)
                arcTo(8f, 8f, 0f, false, false, 192f, 144f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 13.66f, 5.66f)
                lineTo(172f, 183.31f)
                lineToRelative(30.34f, 30.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
            }
        }.build()
        return _ArrowsIn!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsIn: ImageVector? = null
