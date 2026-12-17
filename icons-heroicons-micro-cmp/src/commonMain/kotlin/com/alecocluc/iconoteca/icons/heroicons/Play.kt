package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Micro.Play: ImageVector
    get() {
        if (_Play != null) {
            return _Play!!
        }
        _Play = ImageVector.Builder(
            name = "Play",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.732f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.305f, -1.265f)
                lineToRelative(6.706f, 4.267f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.531f)
                lineToRelative(-6.706f, 4.268f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 12.267f)
                verticalLineTo(3.732f)
                close()
            }
        }.build()
        return _Play!!
    }

@Suppress("ObjectPropertyName")
private var _Play: ImageVector? = null
