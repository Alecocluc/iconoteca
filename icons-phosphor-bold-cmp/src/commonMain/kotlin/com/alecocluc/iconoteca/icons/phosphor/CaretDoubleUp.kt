package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CaretDoubleUp: ImageVector
    get() {
        if (_CaretDoubleUp != null) {
            return _CaretDoubleUp!!
        }
        _CaretDoubleUp = ImageVector.Builder(
            name = "CaretDoubleUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.49f, 199.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(128f, 145f)
                lineTo(56.49f, 216.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineToRelative(80f, -80f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                close()
                moveToRelative(-160f, -63f)
                lineTo(128f, 65f)
                lineToRelative(71.51f, 71.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineToRelative(-80f, -80f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-80f, 80f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                close()
            }
        }.build()
        return _CaretDoubleUp!!
    }

@Suppress("ObjectPropertyName")
private var _CaretDoubleUp: ImageVector? = null
