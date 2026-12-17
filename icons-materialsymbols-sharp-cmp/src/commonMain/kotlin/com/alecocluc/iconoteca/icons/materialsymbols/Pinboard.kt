package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Pinboard: ImageVector
    get() {
        if (_Pinboard != null) {
            return _Pinboard!!
        }
        _Pinboard = ImageVector.Builder(
            name = "Pinboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(254f, 880f)
                lineTo(224f, 850f)
                lineTo(224f, 677f)
                lineTo(80f, 677f)
                lineTo(80f, 609f)
                lineTo(142f, 498f)
                lineTo(142f, 386f)
                lineTo(80f, 386f)
                lineTo(80f, 326f)
                lineTo(428f, 326f)
                lineTo(428f, 386f)
                lineTo(366f, 386f)
                lineTo(366f, 498f)
                lineTo(428f, 609f)
                lineTo(428f, 677f)
                lineTo(284f, 677f)
                lineTo(284f, 850f)
                lineTo(254f, 880f)
                close()
                moveTo(491f, 800f)
                lineTo(491f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(80f, 220f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(491f, 800f)
                close()
                moveTo(144f, 617f)
                lineTo(363f, 617f)
                lineTo(306f, 515f)
                lineTo(306f, 386f)
                lineTo(202f, 386f)
                lineTo(202f, 515f)
                lineTo(144f, 617f)
                close()
                moveTo(254f, 617f)
                close()
            }
        }.build()
        return _Pinboard!!
    }

@Suppress("ObjectPropertyName")
private var _Pinboard: ImageVector? = null
