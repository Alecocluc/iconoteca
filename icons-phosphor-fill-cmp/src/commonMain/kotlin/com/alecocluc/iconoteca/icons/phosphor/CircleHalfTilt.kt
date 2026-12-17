package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CircleHalfTilt: ImageVector
    get() {
        if (_CircleHalfTilt != null) {
            return _CircleHalfTilt!!
        }
        _CircleHalfTilt = ImageVector.Builder(
            name = "CircleHalfTilt",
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
                moveTo(40f, 128f)
                arcTo(88f, 88f, 0f, false, true, 190.2f, 65.8f)
                lineTo(65.8f, 190.2f)
                arcTo(87.76f, 87.76f, 0f, false, true, 40f, 128f)
                close()
            }
        }.build()
        return _CircleHalfTilt!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfTilt: ImageVector? = null
