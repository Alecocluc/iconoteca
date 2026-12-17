package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NumberEight: ImageVector
    get() {
        if (_NumberEight != null) {
            return _NumberEight!!
        }
        _NumberEight = ImageVector.Builder(
            name = "NumberEight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(151.62f, 119.45f)
                arcToRelative(46f, 46f, 0f, true, false, -47.24f, 0f)
                arcToRelative(54f, 54f, 0f, true, false, 47.24f, 0f)
                close()
                moveTo(94f, 80f)
                arcToRelative(34f, 34f, 0f, true, true, 34f, 34f)
                arcTo(34f, 34f, 0f, false, true, 94f, 80f)
                close()
                moveToRelative(34f, 130f)
                arcToRelative(42f, 42f, 0f, true, true, 42f, -42f)
                arcTo(42f, 42f, 0f, false, true, 128f, 210f)
                close()
            }
        }.build()
        return _NumberEight!!
    }

@Suppress("ObjectPropertyName")
private var _NumberEight: ImageVector? = null
