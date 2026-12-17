package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.Moon: ImageVector
    get() {
        if (_Moon != null) {
            return _Moon!!
        }
        _Moon = ImageVector.Builder(
            name = "Moon",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.455f, 2.004f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.26f, 0.77f)
                arcToRelative(7f, 7f, 0f, false, false, 9.958f, 7.967f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.067f, 0.853f)
                arcTo(8.5f, 8.5f, 0f, true, true, 6.647f, 1.921f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.808f, 0.083f)
                close()
            }
        }.build()
        return _Moon!!
    }

@Suppress("ObjectPropertyName")
private var _Moon: ImageVector? = null
