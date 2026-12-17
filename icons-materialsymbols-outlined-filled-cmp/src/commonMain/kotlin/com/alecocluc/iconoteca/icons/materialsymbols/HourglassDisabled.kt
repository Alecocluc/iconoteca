package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HourglassDisabled: ImageVector
    get() {
        if (_HourglassDisabled != null) {
            return _HourglassDisabled!!
        }
        _HourglassDisabled = ImageVector.Builder(
            name = "HourglassDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(794f, 880f)
                lineTo(160f, 880f)
                lineTo(160f, 820f)
                lineTo(248f, 820f)
                lineTo(248f, 693f)
                quadTo(248f, 623f, 288.5f, 564.5f)
                quadTo(329f, 506f, 394f, 480f)
                quadTo(353f, 463f, 317.5f, 429f)
                quadTo(282f, 395f, 264f, 350f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(566f, 480f)
                lineTo(519f, 433f)
                quadTo(576f, 419f, 614f, 372f)
                quadTo(652f, 325f, 652f, 266f)
                lineTo(652f, 140f)
                lineTo(308f, 140f)
                lineTo(308f, 222f)
                lineTo(248f, 162f)
                lineTo(248f, 140f)
                lineTo(226f, 140f)
                lineTo(166f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 140f)
                lineTo(712f, 140f)
                lineTo(712f, 266f)
                quadTo(712f, 336f, 671.5f, 395f)
                quadTo(631f, 454f, 566f, 480f)
                close()
                moveTo(308f, 820f)
                lineTo(652f, 820f)
                lineTo(652f, 738f)
                lineTo(441f, 527f)
                quadTo(384f, 541f, 346f, 587.5f)
                quadTo(308f, 634f, 308f, 693f)
                lineTo(308f, 820f)
                close()
                moveTo(712f, 820f)
                lineTo(734f, 820f)
                lineTo(712f, 798f)
                lineTo(712f, 820f)
                close()
            }
        }.build()
        return _HourglassDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassDisabled: ImageVector? = null
