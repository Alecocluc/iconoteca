package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FanFocus: ImageVector
    get() {
        if (_FanFocus != null) {
            return _FanFocus!!
        }
        _FanFocus = ImageVector.Builder(
            name = "FanFocus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                lineTo(352f, 751f)
                lineTo(394f, 709f)
                lineTo(450f, 765f)
                lineTo(450f, 493f)
                lineTo(510f, 493f)
                lineTo(510f, 765f)
                lineTo(566f, 709f)
                lineTo(608f, 751f)
                lineTo(480f, 880f)
                close()
                moveTo(233f, 727f)
                lineTo(105f, 598f)
                lineTo(147f, 556f)
                lineTo(203f, 612f)
                lineTo(203f, 340f)
                lineTo(263f, 340f)
                lineTo(263f, 612f)
                lineTo(319f, 556f)
                lineTo(361f, 598f)
                lineTo(233f, 727f)
                close()
                moveTo(727f, 727f)
                lineTo(599f, 598f)
                lineTo(641f, 556f)
                lineTo(697f, 612f)
                lineTo(697f, 340f)
                lineTo(757f, 340f)
                lineTo(757f, 612f)
                lineTo(813f, 556f)
                lineTo(855f, 598f)
                lineTo(727f, 727f)
                close()
                moveTo(80f, 429f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 429f)
                lineTo(820f, 429f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 429f)
                lineTo(80f, 429f)
                close()
            }
        }.build()
        return _FanFocus!!
    }

@Suppress("ObjectPropertyName")
private var _FanFocus: ImageVector? = null
