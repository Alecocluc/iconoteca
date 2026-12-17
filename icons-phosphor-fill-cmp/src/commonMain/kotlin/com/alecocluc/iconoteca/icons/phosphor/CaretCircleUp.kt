package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CaretCircleUp: ImageVector
    get() {
        if (_CaretCircleUp != null) {
            return _CaretCircleUp!!
        }
        _CaretCircleUp = ImageVector.Builder(
            name = "CaretCircleUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(45.66f, 125.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(128f, 115.31f)
                lineTo(93.66f, 149.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineToRelative(40f, -40f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(40f, 40f)
                arcTo(8f, 8f, 0f, false, true, 173.66f, 149.66f)
                close()
            }
        }.build()
        return _CaretCircleUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleUp: ImageVector? = null
