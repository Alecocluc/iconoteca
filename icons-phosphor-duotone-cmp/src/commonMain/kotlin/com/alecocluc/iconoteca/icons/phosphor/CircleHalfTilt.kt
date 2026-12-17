package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CircleHalfTilt: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(195.88f, 195.88f)
                arcToRelative(96f, 96f, 0f, false, true, -135.76f, 0f)
                lineTo(195.88f, 60.12f)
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
                moveTo(65.78f, 65.77f)
                arcTo(88.08f, 88.08f, 0f, false, true, 184.3f, 60.39f)
                lineTo(60.38f, 184.31f)
                arcToRelative(88f, 88f, 0f, false, true, 5.4f, -118.54f)
                close()
                moveTo(190.22f, 190.23f)
                arcTo(88.1f, 88.1f, 0f, false, true, 71.7f, 195.61f)
                lineTo(195.62f, 71.69f)
                arcToRelative(88f, 88f, 0f, false, true, -5.4f, 118.54f)
                close()
            }
        }.build()
        return _CircleHalfTilt!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfTilt: ImageVector? = null
