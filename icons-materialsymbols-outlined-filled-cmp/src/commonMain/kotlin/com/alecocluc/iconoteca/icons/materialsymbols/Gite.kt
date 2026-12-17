package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Gite: ImageVector
    get() {
        if (_Gite != null) {
            return _Gite!!
        }
        _Gite = ImageVector.Builder(
            name = "Gite",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 394f)
                lineTo(234f, 240f)
                lineTo(294f, 240f)
                lineTo(294f, 160f)
                lineTo(354f, 160f)
                lineTo(354f, 240f)
                lineTo(726f, 240f)
                lineTo(880f, 394f)
                lineTo(880f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(640f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 419f)
                lineTo(730f, 329f)
                lineTo(640f, 419f)
                lineTo(640f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(580f, 700f)
                lineTo(580f, 460f)
                lineTo(140f, 460f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _Gite!!
    }

@Suppress("ObjectPropertyName")
private var _Gite: ImageVector? = null
