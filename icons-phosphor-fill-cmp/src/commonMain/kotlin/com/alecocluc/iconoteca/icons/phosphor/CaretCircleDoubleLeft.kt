package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CaretCircleDoubleLeft: ImageVector
    get() {
        if (_CaretCircleDoubleLeft != null) {
            return _CaretCircleDoubleLeft!!
        }
        _CaretCircleDoubleLeft = ImageVector.Builder(
            name = "CaretCircleDoubleLeft",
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
                moveToRelative(-83.92f, 99.93f)
                arcToRelative(8f, 8f, 0f, true, true, -11.32f, 11.32f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, 11.32f)
                lineTo(91.29f, 128f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -11.32f, 11.32f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, 11.32f, 11.32f)
                lineTo(147.32f, 128f)
                close()
            }
        }.build()
        return _CaretCircleDoubleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleLeft: ImageVector? = null
