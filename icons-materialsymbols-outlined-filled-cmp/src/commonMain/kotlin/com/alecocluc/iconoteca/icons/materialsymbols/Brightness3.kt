package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Brightness3: ImageVector
    get() {
        if (_Brightness3 != null) {
            return _Brightness3!!
        }
        _Brightness3 = ImageVector.Builder(
            name = "Brightness3",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(365f, 879f)
                quadTo(344f, 879f, 323f, 877f)
                quadTo(302f, 875f, 285f, 872f)
                quadTo(392f, 829f, 455f, 723f)
                quadTo(518f, 617f, 518f, 479f)
                quadTo(518f, 342f, 455f, 236f)
                quadTo(392f, 130f, 285f, 86f)
                quadTo(299f, 83f, 322f, 81f)
                quadTo(345f, 79f, 366f, 79f)
                quadTo(447f, 79f, 518.5f, 110.5f)
                quadTo(590f, 142f, 644f, 196.5f)
                quadTo(698f, 251f, 729f, 324f)
                quadTo(760f, 397f, 760f, 479f)
                quadTo(760f, 561f, 728.5f, 634f)
                quadTo(697f, 707f, 643.5f, 761.5f)
                quadTo(590f, 816f, 518f, 847.5f)
                quadTo(446f, 879f, 365f, 879f)
                close()
            }
        }.build()
        return _Brightness3!!
    }

@Suppress("ObjectPropertyName")
private var _Brightness3: ImageVector? = null
