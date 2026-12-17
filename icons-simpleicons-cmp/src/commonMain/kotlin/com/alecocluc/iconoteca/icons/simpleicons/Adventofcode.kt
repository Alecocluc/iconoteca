package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Adventofcode: ImageVector
    get() {
        if (_Adventofcode != null) {
            return _Adventofcode!!
        }
        _Adventofcode = ImageVector.Builder(
            name = "Adventofcode",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.05f, 13.236f)
                lineToRelative(6.498f, 9.606f)
                lineTo(18.91f, 24f)
                lineToRelative(-6.905f, -9.47f)
                lineTo(5.1f, 24f)
                lineToRelative(-1.637f, -1.158f)
                lineToRelative(6.498f, -9.606f)
                lineTo(0.553f, 9.22f)
                lineToRelative(0.615f, -1.69f)
                lineToRelative(9.596f, 3.463f)
                lineTo(11.087f, 0f)
                horizontalLineToRelative(1.826f)
                lineToRelative(0.323f, 10.993f)
                lineToRelative(9.596f, -3.462f)
                lineToRelative(0.615f, 1.69f)
                lineToRelative(-9.387f, 4.015f)
                close()
            }
        }.build()
        return _Adventofcode!!
    }

@Suppress("ObjectPropertyName")
private var _Adventofcode: ImageVector? = null
