package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CaretCircleDoubleDown: ImageVector
    get() {
        if (_CaretCircleDoubleDown != null) {
            return _CaretCircleDoubleDown!!
        }
        _CaretCircleDoubleDown = ImageVector.Builder(
            name = "CaretCircleDoubleDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.57f, 54.43f)
                arcTo(104.15f, 104.15f, 0f, true, false, 232f, 128f)
                arcTo(104.17f, 104.17f, 0f, false, false, 201.57f, 54.43f)
                close()
                moveToRelative(-35.9f, 95.24f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, -11.32f)
                lineTo(128f, 164.71f)
                lineToRelative(26.35f, -26.36f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, 11.32f)
                close()
                moveToRelative(0f, -56f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, -11.32f)
                lineTo(128f, 108.68f)
                lineToRelative(26.35f, -26.36f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, 11.32f)
                close()
            }
        }.build()
        return _CaretCircleDoubleDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleDown: ImageVector? = null
