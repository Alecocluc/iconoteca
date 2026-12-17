package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BacklightLow: ImageVector
    get() {
        if (_BacklightLow != null) {
            return _BacklightLow!!
        }
        _BacklightLow = ImageVector.Builder(
            name = "BacklightLow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 590f)
                lineTo(80f, 530f)
                lineTo(190f, 530f)
                lineTo(190f, 590f)
                lineTo(80f, 590f)
                close()
                moveTo(261f, 383f)
                lineTo(176f, 298f)
                lineTo(218f, 256f)
                lineTo(303f, 341f)
                lineTo(261f, 383f)
                close()
                moveTo(280f, 720f)
                lineTo(280f, 620f)
                lineTo(680f, 620f)
                lineTo(680f, 720f)
                lineTo(280f, 720f)
                close()
                moveTo(450f, 280f)
                lineTo(450f, 160f)
                lineTo(510f, 160f)
                lineTo(510f, 280f)
                lineTo(450f, 280f)
                close()
                moveTo(698f, 384f)
                lineTo(656f, 341f)
                lineTo(741f, 256f)
                lineTo(783f, 299f)
                lineTo(698f, 384f)
                close()
                moveTo(770f, 590f)
                lineTo(770f, 530f)
                lineTo(880f, 530f)
                lineTo(880f, 590f)
                lineTo(770f, 590f)
                close()
            }
        }.build()
        return _BacklightLow!!
    }

@Suppress("ObjectPropertyName")
private var _BacklightLow: ImageVector? = null
