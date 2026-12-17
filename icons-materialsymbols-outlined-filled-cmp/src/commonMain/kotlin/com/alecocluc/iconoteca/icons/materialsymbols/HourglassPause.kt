package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HourglassPause: ImageVector
    get() {
        if (_HourglassPause != null) {
            return _HourglassPause!!
        }
        _HourglassPause = ImageVector.Builder(
            name = "HourglassPause",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 820f)
                lineTo(248f, 820f)
                lineTo(248f, 693f)
                quadTo(248f, 622f, 288f, 564f)
                quadTo(328f, 506f, 394f, 480f)
                quadTo(328f, 453f, 288f, 395f)
                quadTo(248f, 337f, 248f, 266f)
                lineTo(248f, 140f)
                lineTo(160f, 140f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 140f)
                lineTo(712f, 140f)
                lineTo(712f, 266f)
                quadTo(712f, 337f, 672f, 395f)
                quadTo(632f, 453f, 566f, 480f)
                quadTo(578f, 485f, 592.5f, 492.5f)
                quadTo(607f, 500f, 617f, 508f)
                quadTo(554f, 537f, 517f, 600f)
                quadTo(480f, 663f, 480f, 731f)
                quadTo(480f, 772f, 493f, 810f)
                quadTo(506f, 848f, 531f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(596f, 864.5f)
                quadTo(540f, 809f, 540f, 731f)
                quadTo(540f, 652f, 596f, 596f)
                quadTo(652f, 540f, 730f, 540f)
                quadTo(808f, 540f, 864f, 596f)
                quadTo(920f, 652f, 920f, 731f)
                quadTo(920f, 809f, 864f, 864.5f)
                quadTo(808f, 920f, 730f, 920f)
                quadTo(652f, 920f, 596f, 864.5f)
                close()
                moveTo(660f, 807f)
                lineTo(695f, 807f)
                lineTo(695f, 652f)
                lineTo(660f, 652f)
                lineTo(660f, 807f)
                close()
                moveTo(765f, 807f)
                lineTo(800f, 808f)
                lineTo(800f, 652f)
                lineTo(765f, 652f)
                lineTo(765f, 807f)
                close()
            }
        }.build()
        return _HourglassPause!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassPause: ImageVector? = null
