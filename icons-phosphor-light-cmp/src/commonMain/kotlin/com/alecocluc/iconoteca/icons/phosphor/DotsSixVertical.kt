package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DotsSixVertical: ImageVector
    get() {
        if (_DotsSixVertical != null) {
            return _DotsSixVertical!!
        }
        _DotsSixVertical = ImageVector.Builder(
            name = "DotsSixVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(102f, 60f)
                arcTo(10f, 10f, 0f, true, true, 92f, 50f)
                arcTo(10f, 10f, 0f, false, true, 102f, 60f)
                close()
                moveToRelative(62f, 10f)
                arcToRelative(10f, 10f, 0f, true, false, -10f, -10f)
                arcTo(10f, 10f, 0f, false, false, 164f, 70f)
                close()
                moveTo(92f, 118f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 92f, 118f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 164f, 118f)
                close()
                moveTo(92f, 186f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 92f, 186f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(10f, 10f, 0f, true, false, 10f, 10f)
                arcTo(10f, 10f, 0f, false, false, 164f, 186f)
                close()
            }
        }.build()
        return _DotsSixVertical!!
    }

@Suppress("ObjectPropertyName")
private var _DotsSixVertical: ImageVector? = null
