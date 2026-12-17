package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Korvue: ImageVector
    get() {
        if (_Korvue != null) {
            return _Korvue!!
        }
        _Korvue = ImageVector.Builder(
            name = "Korvue",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(387.6f, 34f)
                lineToRelative(-327f, 0f)
                curveTo(27.9f, 34f, 1.1f, 60.8f, 1.1f, 93.5f)
                lineToRelative(0f, 327.1f)
                curveToRelative(0f, 32.6f, 26.8f, 59.4f, 59.5f, 59.4f)
                lineToRelative(327.1f, 0f)
                curveToRelative(33f, 0f, 59.5f, -26.8f, 59.5f, -59.5f)
                lineToRelative(0f, -327f)
                curveTo(447.1f, 60.8f, 420.3f, 34f, 387.6f, 34f)
                close()
                moveTo(88.2f, 120.8f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 116f)
                lineToRelative(61.8f, -116f)
                lineToRelative(110.9f, 0f)
                lineToRelative(-81.2f, 132f)
                lineToRelative(-187.5f, 0f)
                lineToRelative(0f, -132f)
                close()
                moveTo(250f, 392.9f)
                lineToRelative(-65.7f, -113.6f)
                lineToRelative(0f, 113.6f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -130.8f)
                lineToRelative(191.5f, 0f)
                lineToRelative(88.6f, 130.8f)
                lineToRelative(-118.4f, 0f)
                close()
            }
        }.build()
        return _Korvue!!
    }

@Suppress("ObjectPropertyName")
private var _Korvue: ImageVector? = null
