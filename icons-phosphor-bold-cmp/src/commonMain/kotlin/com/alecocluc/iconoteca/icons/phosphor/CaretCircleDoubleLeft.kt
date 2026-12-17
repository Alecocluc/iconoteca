package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretCircleDoubleLeft: ImageVector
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
                moveTo(204.4f, 51.6f)
                arcToRelative(108f, 108f, 0f, true, false, 0f, 152.8f)
                arcTo(108.16f, 108.16f, 0f, false, false, 204.4f, 51.6f)
                close()
                moveToRelative(-17f, 135.82f)
                arcToRelative(84f, 84f, 0f, true, true, 0f, -118.84f)
                arcTo(84.12f, 84.12f, 0f, false, true, 187.42f, 187.42f)
                close()
                moveToRelative(-10.91f, -82.95f)
                lineTo(153f, 128f)
                lineToRelative(23.53f, 23.53f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, 17f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
                moveToRelative(-56f, 0f)
                lineTo(97f, 128f)
                lineToRelative(23.52f, 23.53f)
                arcToRelative(12f, 12f, 0f, true, true, -17f, 17f)
                lineToRelative(-32f, -32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(32f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, 17f)
                close()
            }
        }.build()
        return _CaretCircleDoubleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleLeft: ImageVector? = null
