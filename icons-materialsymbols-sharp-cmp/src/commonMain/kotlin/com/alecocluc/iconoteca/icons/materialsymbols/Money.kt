package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Money: ImageVector
    get() {
        if (_Money != null) {
            return _Money!!
        }
        _Money = ImageVector.Builder(
            name = "Money",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(572f, 641f)
                lineTo(763f, 641f)
                lineTo(763f, 319f)
                lineTo(572f, 319f)
                lineTo(572f, 641f)
                close()
                moveTo(632f, 581f)
                lineTo(632f, 379f)
                lineTo(703f, 379f)
                lineTo(703f, 581f)
                lineTo(632f, 581f)
                close()
                moveTo(324f, 641f)
                lineTo(510f, 641f)
                lineTo(510f, 319f)
                lineTo(324f, 319f)
                lineTo(324f, 641f)
                close()
                moveTo(384f, 581f)
                lineTo(384f, 379f)
                lineTo(450f, 379f)
                lineTo(450f, 581f)
                lineTo(384f, 581f)
                close()
                moveTo(197f, 641f)
                lineTo(257f, 641f)
                lineTo(257f, 319f)
                lineTo(197f, 319f)
                lineTo(197f, 641f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Money!!
    }

@Suppress("ObjectPropertyName")
private var _Money: ImageVector? = null
