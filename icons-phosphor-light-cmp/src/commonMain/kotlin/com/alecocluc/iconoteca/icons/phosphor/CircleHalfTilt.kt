package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CircleHalfTilt: ImageVector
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
                moveTo(200.12f, 55.88f)
                arcTo(102f, 102f, 0f, true, false, 55.88f, 200.13f)
                arcTo(102f, 102f, 0f, true, false, 200.12f, 55.88f)
                close()
                moveTo(90f, 209.62f)
                arcToRelative(89.61f, 89.61f, 0f, false, true, -21.23f, -13.89f)
                lineTo(90f, 174.49f)
                close()
                moveToRelative(32f, 8.16f)
                arcToRelative(90f, 90f, 0f, false, true, -20f, -3.58f)
                verticalLineTo(162.49f)
                lineToRelative(20f, -20f)
                close()
                moveToRelative(32f, -3.58f)
                arcToRelative(89.8f, 89.8f, 0f, false, true, -20f, 3.58f)
                verticalLineTo(130.49f)
                lineToRelative(20f, -20f)
                close()
                moveToRelative(32f, -17.4f)
                arcToRelative(89.45f, 89.45f, 0f, false, true, -20f, 12.83f)
                verticalLineTo(98.49f)
                lineToRelative(20f, -20f)
                close()
                moveTo(60.27f, 187.24f)
                arcToRelative(90f, 90f, 0f, false, true, 127f, -127f)
                close()
                moveTo(198f, 184.57f)
                verticalLineTo(71.43f)
                arcToRelative(90f, 90f, 0f, false, true, 0f, 113.14f)
                close()
            }
        }.build()
        return _CircleHalfTilt!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfTilt: ImageVector? = null
