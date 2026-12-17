package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CaretCircleDoubleUp: ImageVector
    get() {
        if (_CaretCircleDoubleUp != null) {
            return _CaretCircleDoubleUp!!
        }
        _CaretCircleDoubleUp = ImageVector.Builder(
            name = "CaretCircleDoubleUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(201.58f, 54.43f)
                arcToRelative(104f, 104f, 0f, true, false, 0f, 147.14f)
                arcTo(104.17f, 104.17f, 0f, false, false, 201.58f, 54.43f)
                close()
                moveToRelative(-35.9f, 119.25f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(128f, 147.32f)
                lineToRelative(-26.35f, 26.36f)
                arcToRelative(8f, 8f, 0f, true, true, -11.32f, -11.32f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 165.68f, 173.68f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineTo(128f, 91.29f)
                lineToRelative(-26.35f, 26.36f)
                arcToRelative(8f, 8f, 0f, true, true, -11.32f, -11.32f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineToRelative(32f, 32f)
                arcTo(8f, 8f, 0f, false, true, 165.68f, 117.65f)
                close()
            }
        }.build()
        return _CaretCircleDoubleUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleUp: ImageVector? = null
