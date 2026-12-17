package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretCircleDoubleRight: ImageVector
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
                moveTo(204.4f, 51.6f)
                arcToRelative(108f, 108f, 0f, true, false, 0f, 152.8f)
                arcTo(108.16f, 108.16f, 0f, false, false, 204.4f, 51.6f)
                close()
                moveToRelative(-17f, 135.82f)
                arcToRelative(84f, 84f, 0f, true, true, 0f, -118.84f)
                arcTo(84.12f, 84.12f, 0f, false, true, 187.42f, 187.42f)
                close()
                moveToRelative(-58.93f, -67.91f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(103f, 128f)
                lineTo(79.49f, 104.47f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                close()
                moveToRelative(56f, 17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(159f, 128f)
                lineToRelative(-23.52f, -23.53f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineToRelative(32f, 32f)
                arcTo(12f, 12f, 0f, false, true, 184.51f, 136.49f)
                close()
            }
        }.build()
        return _CaretCircleDoubleRight!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleDoubleRight: ImageVector? = null
