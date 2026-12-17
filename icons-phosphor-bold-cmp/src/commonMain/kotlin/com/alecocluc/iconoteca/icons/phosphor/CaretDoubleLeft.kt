package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretDoubleLeft: ImageVector
    get() {
        if (_CaretDoubleLeft != null) {
            return _CaretDoubleLeft!!
        }
        _CaretDoubleLeft = ImageVector.Builder(
            name = "CaretDoubleLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208.49f, 199.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineToRelative(-80f, -80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineToRelative(80f, -80f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(137f, 128f)
                close()
                moveTo(57f, 128f)
                lineToRelative(71.52f, -71.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineToRelative(-80f, 80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(80f, 80f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
            }
        }.build()
        return _CaretDoubleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleLeft: ImageVector? = null
