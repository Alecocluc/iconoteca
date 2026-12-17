package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AutoFixOff: ImageVector
    get() {
        if (_AutoFixOff != null) {
            return _AutoFixOff!!
        }
        _AutoFixOff = ImageVector.Builder(
            name = "AutoFixOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20f, 7f)
                lineToRelative(0.94f, -2.06f)
                lineTo(23f, 4f)
                lineToRelative(-2.06f, -0.94f)
                lineTo(20f, 1f)
                lineToRelative(-0.94f, 2.06f)
                lineTo(17f, 4f)
                lineToRelative(2.06f, 0.94f)
                close()
                moveToRelative(-5.83f, 1.42f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(-1.46f, 1.46f)
                lineToRelative(1.42f, 1.42f)
                lineToRelative(2.87f, -2.88f)
                lineToRelative(-4.24f, -4.24f)
                lineToRelative(-2.88f, 2.87f)
                lineToRelative(1.42f, 1.42f)
                close()
                moveTo(1.39f, 4.22f)
                lineToRelative(7.07f, 7.07f)
                lineToRelative(-6.87f, 6.88f)
                lineToRelative(4.24f, 4.24f)
                lineToRelative(6.88f, -6.87f)
                lineToRelative(7.07f, 7.07f)
                lineToRelative(1.41f, -1.42f)
                lineTo(2.81f, 2.81f)
                close()
            }
        }.build()
        return _AutoFixOff!!
    }

@Suppress("ObjectPropertyName")
private var _AutoFixOff: ImageVector? = null
