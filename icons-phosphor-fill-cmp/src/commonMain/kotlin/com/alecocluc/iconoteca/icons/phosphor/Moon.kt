package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Moon: ImageVector
    get() {
        if (_Moon != null) {
            return _Moon!!
        }
        _Moon = ImageVector.Builder(
            name = "Moon",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.54f, 150.21f)
                arcToRelative(104.84f, 104.84f, 0f, false, true, -37f, 52.91f)
                arcTo(104f, 104f, 0f, false, true, 32f, 120f)
                arcTo(103.09f, 103.09f, 0f, false, true, 52.88f, 57.48f)
                arcToRelative(104.84f, 104.84f, 0f, false, true, 52.91f, -37f)
                arcToRelative(8f, 8f, 0f, false, true, 10f, 10f)
                arcToRelative(88.08f, 88.08f, 0f, false, false, 109.8f, 109.8f)
                arcToRelative(8f, 8f, 0f, false, true, 10f, 10f)
                close()
            }
        }.build()
        return _Moon!!
    }

@Suppress("ObjectPropertyName")
private var _Moon: ImageVector? = null
