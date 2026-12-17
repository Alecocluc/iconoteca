package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Hallway: ImageVector
    get() {
        if (_Hallway != null) {
            return _Hallway!!
        }
        _Hallway = ImageVector.Builder(
            name = "Hallway",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 160f)
                lineTo(321f, 160f)
                lineTo(481f, 0f)
                lineTo(642f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 220f)
                lineTo(180f, 220f)
                lineTo(180f, 820f)
                close()
                moveTo(235f, 721f)
                lineTo(727f, 721f)
                lineTo(579f, 522f)
                lineTo(447f, 696f)
                lineTo(354f, 567f)
                lineTo(235f, 721f)
                close()
                moveTo(388f, 160f)
                lineTo(574f, 160f)
                lineTo(481f, 67f)
                lineTo(388f, 160f)
                close()
                moveTo(180f, 820f)
                lineTo(180f, 220f)
                lineTo(180f, 820f)
                close()
            }
        }.build()
        return _Hallway!!
    }

@Suppress("ObjectPropertyName")
private var _Hallway: ImageVector? = null
