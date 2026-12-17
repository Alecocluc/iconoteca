package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberNine: ImageVector
    get() {
        if (_NumberNine != null) {
            return _NumberNine!!
        }
        _NumberNine = ImageVector.Builder(
            name = "NumberNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 96f)
                arcToRelative(60f, 60f, 0f, true, false, -60f, 60f)
                arcToRelative(59.21f, 59.21f, 0f, false, false, 7.81f, -0.53f)
                lineToRelative(-26.27f, 46.64f)
                arcToRelative(12f, 12f, 0f, false, false, 20.92f, 11.78f)
                lineToRelative(49.54f, -88f)
                arcTo(59.57f, 59.57f, 0f, false, false, 188f, 96f)
                close()
                moveTo(92f, 96f)
                arcToRelative(36f, 36f, 0f, true, true, 36f, 36f)
                arcTo(36f, 36f, 0f, false, true, 92f, 96f)
                close()
            }
        }.build()
        return _NumberNine!!
    }

@Suppress("ObjectPropertyName")
private var _NumberNine: ImageVector? = null
