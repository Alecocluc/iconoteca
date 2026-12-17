package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Prohibit: ImageVector
    get() {
        if (_Prohibit != null) {
            return _Prohibit!!
        }
        _Prohibit = ImageVector.Builder(
            name = "Prohibit",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 128f)
                arcToRelative(71.69f, 71.69f, 0f, false, true, -15.78f, 44.91f)
                lineTo(83.09f, 71.78f)
                arcTo(71.95f, 71.95f, 0f, false, true, 200f, 128f)
                close()
                moveTo(56f, 128f)
                arcToRelative(71.95f, 71.95f, 0f, false, false, 116.91f, 56.22f)
                lineTo(71.78f, 83.09f)
                arcTo(71.69f, 71.69f, 0f, false, false, 56f, 128f)
                close()
                moveToRelative(180f, 0f)
                arcTo(108f, 108f, 0f, true, true, 128f, 20f)
                arcTo(108.12f, 108.12f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-20f, 0f)
                arcToRelative(88f, 88f, 0f, true, false, -88f, 88f)
                arcTo(88.1f, 88.1f, 0f, false, false, 216f, 128f)
                close()
            }
        }.build()
        return _Prohibit!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibit: ImageVector? = null
