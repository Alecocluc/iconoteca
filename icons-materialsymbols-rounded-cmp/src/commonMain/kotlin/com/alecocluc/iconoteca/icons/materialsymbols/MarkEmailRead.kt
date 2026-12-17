package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MarkEmailRead: ImageVector
    get() {
        if (_MarkEmailRead != null) {
            return _MarkEmailRead!!
        }
        _MarkEmailRead = ImageVector.Builder(
            name = "MarkEmailRead",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 220f)
                lineTo(478f, 433f)
                lineTo(812f, 220f)
                lineTo(144f, 220f)
                close()
                moveTo(140f, 788f)
                quadTo(115.25f, 788f, 97.63f, 770.37f)
                quadTo(80f, 752.75f, 80f, 728f)
                lineTo(80f, 220f)
                quadTo(80f, 195.25f, 97.63f, 177.62f)
                quadTo(115.25f, 160f, 140f, 160f)
                lineTo(817f, 160f)
                quadTo(841.75f, 160f, 859.38f, 177.62f)
                quadTo(877f, 195.25f, 877f, 220f)
                lineTo(877f, 490f)
                quadTo(877f, 502.75f, 868.32f, 511.37f)
                quadTo(859.65f, 520f, 846.82f, 520f)
                quadTo(834f, 520f, 825.5f, 511.37f)
                quadTo(817f, 502.75f, 817f, 490f)
                lineTo(817f, 276f)
                lineTo(494.24f, 482.79f)
                quadTo(491f, 485f, 478f, 487f)
                quadTo(473f, 487f, 469.5f, 486f)
                quadTo(466f, 485f, 462f, 483f)
                lineTo(140f, 276f)
                lineTo(140f, 728f)
                lineTo(410f, 728f)
                quadTo(422.75f, 728f, 431.38f, 736.68f)
                quadTo(440f, 745.35f, 440f, 758.18f)
                quadTo(440f, 771f, 431.38f, 779.5f)
                quadTo(422.75f, 788f, 410f, 788f)
                lineTo(140f, 788f)
                close()
                moveTo(479f, 532f)
                close()
                moveTo(478f, 433f)
                close()
                moveTo(479f, 489f)
                close()
                moveTo(633f, 794f)
                lineTo(856f, 571f)
                quadTo(865f, 562f, 877f, 562.5f)
                quadTo(889f, 563f, 898f, 572f)
                quadTo(907f, 581f, 907f, 593.5f)
                quadTo(907f, 606f, 898f, 615f)
                lineTo(654f, 859f)
                quadTo(645f, 868f, 633f, 868f)
                quadTo(621f, 868f, 612f, 859f)
                lineTo(493f, 740f)
                quadTo(484f, 731f, 484.5f, 718.5f)
                quadTo(485f, 706f, 494f, 697f)
                quadTo(503f, 688f, 515.5f, 688f)
                quadTo(528f, 688f, 537f, 697f)
                lineTo(633f, 794f)
                close()
            }
        }.build()
        return _MarkEmailRead!!
    }

@Suppress("ObjectPropertyName")
private var _MarkEmailRead: ImageVector? = null
