package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretLeft: ImageVector
    get() {
        if (_CaretLeft != null) {
            return _CaretLeft!!
        }
        _CaretLeft = ImageVector.Builder(
            name = "CaretLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168.49f, 199.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-80f, -80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(80f, -80f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(97f, 128f)
                close()
            }
        }.build()
        return _CaretLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretLeft: ImageVector? = null
