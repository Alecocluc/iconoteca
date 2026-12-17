package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HourglassPause: ImageVector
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
                moveTo(497f, 820f)
                close()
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
                quadTo(607f, 513f, 593f, 522.5f)
                quadTo(579f, 532f, 565f, 544f)
                quadTo(546f, 533f, 524.5f, 527.5f)
                quadTo(503f, 522f, 480f, 522f)
                quadTo(408f, 522f, 358f, 571.5f)
                quadTo(308f, 621f, 308f, 693f)
                lineTo(308f, 820f)
                lineTo(497f, 820f)
                quadTo(504f, 837f, 512f, 851.5f)
                quadTo(520f, 866f, 531f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(602f, 388f)
                quadTo(652f, 338f, 652f, 266f)
                lineTo(652f, 140f)
                lineTo(308f, 140f)
                lineTo(308f, 266f)
                quadTo(308f, 338f, 358f, 388f)
                quadTo(408f, 438f, 480f, 438f)
                quadTo(552f, 438f, 602f, 388f)
                close()
                moveTo(765f, 807f)
                lineTo(800f, 808f)
                lineTo(800f, 652f)
                lineTo(765f, 652f)
                lineTo(765f, 807f)
                close()
                moveTo(660f, 807f)
                lineTo(695f, 807f)
                lineTo(695f, 652f)
                lineTo(660f, 652f)
                lineTo(660f, 807f)
                close()
                moveTo(596f, 864.6f)
                quadTo(540f, 809.2f, 540f, 730.6f)
                quadTo(540f, 652f, 596f, 596f)
                quadTo(652f, 540f, 730f, 540f)
                quadTo(808f, 540f, 864f, 595.87f)
                quadTo(920f, 651.73f, 920f, 731f)
                quadTo(920f, 809.43f, 864f, 864.72f)
                quadTo(808f, 920f, 730f, 920f)
                quadTo(652f, 920f, 596f, 864.6f)
                close()
                moveTo(480f, 140f)
                close()
            }
        }.build()
        return _HourglassPause!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassPause: ImageVector? = null
