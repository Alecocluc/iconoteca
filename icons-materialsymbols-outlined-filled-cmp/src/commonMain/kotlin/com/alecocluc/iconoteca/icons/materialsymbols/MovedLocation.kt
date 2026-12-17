package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MovedLocation: ImageVector
    get() {
        if (_MovedLocation != null) {
            return _MovedLocation!!
        }
        _MovedLocation = ImageVector.Builder(
            name = "MovedLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(734f, 506f)
                lineTo(692f, 464f)
                lineTo(785f, 371f)
                quadTo(684f, 354f, 596.5f, 384f)
                quadTo(509f, 414f, 435f, 486f)
                quadTo(480f, 383f, 576.5f, 326.5f)
                quadTo(673f, 270f, 786f, 270f)
                lineTo(692f, 176f)
                lineTo(734f, 134f)
                lineTo(920f, 320f)
                lineTo(734f, 506f)
                close()
                moveTo(480f, 880f)
                quadTo(469f, 880f, 460f, 874.5f)
                quadTo(451f, 869f, 446f, 860f)
                lineTo(439f, 846f)
                quadTo(428f, 825f, 415f, 805.5f)
                quadTo(402f, 786f, 386f, 768f)
                quadTo(344f, 718f, 296.5f, 675f)
                quadTo(249f, 632f, 213f, 578f)
                quadTo(187f, 539f, 173.5f, 494f)
                quadTo(160f, 449f, 160f, 401f)
                quadTo(160f, 268f, 252.5f, 174f)
                quadTo(345f, 80f, 479f, 80f)
                quadTo(527f, 80f, 570.5f, 93.5f)
                quadTo(614f, 107f, 652f, 131f)
                lineTo(609f, 174f)
                quadTo(580f, 157f, 547f, 148.5f)
                quadTo(514f, 140f, 479f, 140f)
                quadTo(370f, 140f, 295f, 216.5f)
                quadTo(220f, 293f, 220f, 401f)
                quadTo(220f, 440f, 231f, 476f)
                quadTo(242f, 512f, 263f, 544f)
                quadTo(294f, 590f, 334f, 628f)
                quadTo(374f, 666f, 412f, 708f)
                quadTo(431f, 728f, 447.5f, 750f)
                quadTo(464f, 772f, 479f, 795f)
                quadTo(493f, 772f, 509f, 750.5f)
                quadTo(525f, 729f, 545f, 708f)
                quadTo(582f, 669f, 621.5f, 632f)
                quadTo(661f, 595f, 693f, 550f)
                lineTo(734f, 591f)
                quadTo(705f, 636f, 660.5f, 678f)
                quadTo(616f, 720f, 574f, 768f)
                quadTo(558f, 787f, 544.5f, 806f)
                quadTo(531f, 825f, 520f, 846f)
                lineTo(513f, 860f)
                quadTo(508f, 870f, 499f, 875f)
                quadTo(490f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _MovedLocation!!
    }

@Suppress("ObjectPropertyName")
private var _MovedLocation: ImageVector? = null
