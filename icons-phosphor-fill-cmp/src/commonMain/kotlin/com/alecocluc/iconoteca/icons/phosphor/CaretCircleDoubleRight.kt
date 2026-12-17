package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CaretCircleDoubleRight: ImageVector
    get() {
        if (_CaretCircleDoubleRight != null) {
            return _CaretCircleDoubleRight!!
        }
        _CaretCircleDoubleRight = ImageVector.Builder(
            name = "CaretCircleDoubleRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.57f, 54.42f)
                arcToRelative(104f, 104f, 0f, true, false, 0f, 147.15f)
                arcTo(104.17f, 104.17f, 0f, false, false, 201.57f, 54.42f)
                close()
                moveToRelative(-75.91f, 79.24f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, true, true, -11.32f, -11.32f)
                lineTo(108.68f, 128f)
                lineTo(82.32f, 101.64f)
                arcTo(8f, 8f, 0f, true, true, 93.64f, 90.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 125.66f, 133.66f)
                close()
                moveToRelative(56f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, -11.32f)
                lineTo(164.71f, 128f)
                lineToRelative(-26.36f, -26.36f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, -11.32f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 181.68f, 133.66f)
                close()
            }
        }.build()
        return _CaretCircleDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleRight: ImageVector? = null
