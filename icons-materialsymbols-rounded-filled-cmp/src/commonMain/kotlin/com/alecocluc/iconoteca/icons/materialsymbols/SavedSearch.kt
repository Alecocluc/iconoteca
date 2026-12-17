package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SavedSearch: ImageVector
    get() {
        if (_SavedSearch != null) {
            return _SavedSearch!!
        }
        _SavedSearch = ImageVector.Builder(
            name = "SavedSearch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(376f, 427f)
                lineTo(322f, 467f)
                quadTo(317f, 470f, 313f, 467f)
                quadTo(309f, 464f, 311f, 459f)
                lineTo(332f, 395f)
                lineTo(277f, 352f)
                quadTo(272f, 349f, 274f, 344f)
                quadTo(276f, 339f, 281f, 339f)
                lineTo(346f, 339f)
                lineTo(369f, 273f)
                quadTo(371f, 268f, 376f, 268f)
                quadTo(381f, 268f, 383f, 273f)
                lineTo(406f, 339f)
                lineTo(470f, 339f)
                quadTo(475f, 339f, 477f, 344f)
                quadTo(479f, 349f, 474f, 352f)
                lineTo(419f, 395f)
                lineTo(440f, 459f)
                quadTo(442f, 464f, 438f, 467f)
                quadTo(434f, 470f, 429f, 467f)
                lineTo(376f, 427f)
                close()
                moveTo(378f, 631f)
                quadTo(270f, 631f, 195f, 556f)
                quadTo(120f, 481f, 120f, 375f)
                quadTo(120f, 269f, 195f, 194f)
                quadTo(270f, 119f, 377f, 119f)
                quadTo(483f, 119f, 557.5f, 194f)
                quadTo(632f, 269f, 632f, 375f)
                quadTo(632f, 418f, 618f, 458f)
                quadTo(604f, 498f, 576f, 533f)
                lineTo(818f, 773f)
                quadTo(827f, 782f, 827f, 795f)
                quadTo(827f, 808f, 818f, 817f)
                quadTo(809f, 826f, 796f, 826f)
                quadTo(783f, 826f, 774f, 817f)
                lineTo(533f, 576f)
                quadTo(503f, 602f, 463f, 616.5f)
                quadTo(423f, 631f, 378f, 631f)
                close()
                moveTo(377f, 571f)
                quadTo(458f, 571f, 515f, 513.5f)
                quadTo(572f, 456f, 572f, 375f)
                quadTo(572f, 294f, 515f, 236.5f)
                quadTo(458f, 179f, 377f, 179f)
                quadTo(295f, 179f, 237.5f, 236.5f)
                quadTo(180f, 294f, 180f, 375f)
                quadTo(180f, 456f, 237.5f, 513.5f)
                quadTo(295f, 571f, 377f, 571f)
                close()
            }
        }.build()
        return _SavedSearch!!
    }

@Suppress("ObjectPropertyName")
private var _SavedSearch: ImageVector? = null
