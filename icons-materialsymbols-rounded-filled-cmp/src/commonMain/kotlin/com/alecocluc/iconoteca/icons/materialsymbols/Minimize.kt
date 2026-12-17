package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Minimize: ImageVector
    get() {
        if (_Minimize != null) {
            return _Minimize!!
        }
        _Minimize = ImageVector.Builder(
            name = "Minimize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270f, 840f)
                quadTo(257.25f, 840f, 248.63f, 831.32f)
                quadTo(240f, 822.65f, 240f, 809.82f)
                quadTo(240f, 797f, 248.63f, 788.5f)
                quadTo(257.25f, 780f, 270f, 780f)
                lineTo(691f, 780f)
                quadTo(703.75f, 780f, 712.38f, 788.68f)
                quadTo(721f, 797.35f, 721f, 810.18f)
                quadTo(721f, 823f, 712.38f, 831.5f)
                quadTo(703.75f, 840f, 691f, 840f)
                lineTo(270f, 840f)
                close()
            }
        }.build()
        return _Minimize!!
    }

@Suppress("ObjectPropertyName")
private var _Minimize: ImageVector? = null
