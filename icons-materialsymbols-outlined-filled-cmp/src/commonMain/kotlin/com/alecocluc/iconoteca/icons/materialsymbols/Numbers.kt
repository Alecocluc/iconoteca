package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Numbers: ImageVector
    get() {
        if (_Numbers != null) {
            return _Numbers!!
        }
        _Numbers = ImageVector.Builder(
            name = "Numbers",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239f, 800f)
                lineTo(279f, 641f)
                lineTo(120f, 641f)
                lineTo(135f, 581f)
                lineTo(294f, 581f)
                lineTo(345f, 379f)
                lineTo(186f, 379f)
                lineTo(201f, 319f)
                lineTo(360f, 319f)
                lineTo(399f, 160f)
                lineTo(458f, 160f)
                lineTo(419f, 319f)
                lineTo(622f, 319f)
                lineTo(661f, 160f)
                lineTo(720f, 160f)
                lineTo(681f, 319f)
                lineTo(840f, 319f)
                lineTo(825f, 379f)
                lineTo(666f, 379f)
                lineTo(615f, 581f)
                lineTo(774f, 581f)
                lineTo(759f, 641f)
                lineTo(600f, 641f)
                lineTo(560f, 800f)
                lineTo(501f, 800f)
                lineTo(541f, 641f)
                lineTo(338f, 641f)
                lineTo(298f, 800f)
                lineTo(239f, 800f)
                close()
                moveTo(353f, 581f)
                lineTo(556f, 581f)
                lineTo(607f, 379f)
                lineTo(404f, 379f)
                lineTo(353f, 581f)
                close()
            }
        }.build()
        return _Numbers!!
    }

@Suppress("ObjectPropertyName")
private var _Numbers: ImageVector? = null
