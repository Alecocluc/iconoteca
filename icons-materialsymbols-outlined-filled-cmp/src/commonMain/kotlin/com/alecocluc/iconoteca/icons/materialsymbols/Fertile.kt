package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Fertile: ImageVector
    get() {
        if (_Fertile != null) {
            return _Fertile!!
        }
        _Fertile = ImageVector.Builder(
            name = "Fertile",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                lineTo(80f, 100f)
                lineTo(321f, 281f)
                quadTo(352f, 234f, 391.5f, 184f)
                quadTo(431f, 134f, 480f, 80f)
                quadTo(525f, 130f, 566f, 181.5f)
                quadTo(607f, 233f, 638f, 281f)
                lineTo(880f, 100f)
                lineTo(880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
            }
        }.build()
        return _Fertile!!
    }

@Suppress("ObjectPropertyName")
private var _Fertile: ImageVector? = null
