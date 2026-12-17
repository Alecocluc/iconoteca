package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VideoSearch: ImageVector
    get() {
        if (_VideoSearch != null) {
            return _VideoSearch!!
        }
        _VideoSearch = ImageVector.Builder(
            name = "VideoSearch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(318f, 444f)
                lineTo(318f, 305f)
                quadTo(318f, 296f, 325.5f, 291.5f)
                quadTo(333f, 287f, 341f, 292f)
                lineTo(452f, 361f)
                quadTo(459f, 366f, 459f, 374f)
                quadTo(459f, 382f, 452f, 387f)
                lineTo(341f, 457f)
                quadTo(333f, 462f, 325.5f, 457.5f)
                quadTo(318f, 453f, 318f, 444f)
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
        return _VideoSearch!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSearch: ImageVector? = null
