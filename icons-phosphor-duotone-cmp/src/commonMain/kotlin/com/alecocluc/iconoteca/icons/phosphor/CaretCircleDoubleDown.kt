package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CaretCircleDoubleDown: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(195.88f, 195.88f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -135.76f)
                arcTo(96f, 96f, 0f, false, true, 195.88f, 195.88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.54f, 54.46f)
                arcTo(104f, 104f, 0f, false, false, 54.46f, 201.54f)
                arcTo(104f, 104f, 0f, false, false, 201.54f, 54.46f)
                close()
                moveTo(190.23f, 190.23f)
                arcToRelative(88f, 88f, 0f, true, true, 0f, -124.46f)
                arcTo(88.11f, 88.11f, 0f, false, true, 190.23f, 190.23f)
                close()
                moveTo(165.66f, 82.34f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 108.69f)
                lineToRelative(26.34f, -26.35f)
                arcTo(8f, 8f, 0f, false, true, 165.66f, 82.34f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 11.32f)
                lineToRelative(-32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(128f, 164.69f)
                lineToRelative(26.34f, -26.35f)
                arcTo(8f, 8f, 0f, false, true, 165.66f, 138.34f)
                close()
            }
        }.build()
        return _CaretCircleDoubleDown!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleDown: ImageVector? = null
