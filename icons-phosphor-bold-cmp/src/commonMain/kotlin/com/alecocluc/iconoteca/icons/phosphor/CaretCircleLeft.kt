package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretCircleLeft: ImageVector
    get() {
        if (_CaretCircleLeft != null) {
            return _CaretCircleLeft!!
        }
        _CaretCircleLeft = ImageVector.Builder(
            name = "CaretCircleLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(0f, 192f)
                arcToRelative(84f, 84f, 0f, true, true, 84f, -84f)
                arcTo(84.09f, 84.09f, 0f, false, true, 128f, 212f)
                close()
                moveTo(152.49f, 96.49f)
                lineTo(121f, 128f)
                lineToRelative(31.52f, 31.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-40f, -40f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(40f, -40f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _CaretCircleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretCircleLeft: ImageVector? = null
