package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowLeft: ImageVector
    get() {
        if (_ArrowLeft != null) {
            return _ArrowLeft!!
        }
        _ArrowLeft = ImageVector.Builder(
            name = "ArrowLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(69f)
                lineToRelative(51.52f, 51.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-72f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(72f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(69f, 116f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 128f)
                close()
            }
        }.build()
        return _ArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLeft: ImageVector? = null
