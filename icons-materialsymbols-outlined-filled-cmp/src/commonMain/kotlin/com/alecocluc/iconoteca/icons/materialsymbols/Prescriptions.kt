package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Prescriptions: ImageVector
    get() {
        if (_Prescriptions != null) {
            return _Prescriptions!!
        }
        _Prescriptions = ImageVector.Builder(
            name = "Prescriptions",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(736f, 882f)
                lineTo(789f, 829f)
                lineTo(611f, 651f)
                lineTo(558f, 704f)
                quadTo(521f, 741f, 521f, 793f)
                quadTo(521f, 845f, 558f, 882f)
                quadTo(595f, 919f, 647f, 919f)
                quadTo(699f, 919f, 736f, 882f)
                close()
                moveTo(831f, 787f)
                lineTo(884f, 734f)
                quadTo(921f, 697f, 921f, 645f)
                quadTo(921f, 593f, 884f, 556f)
                quadTo(847f, 519f, 795f, 519f)
                quadTo(743f, 519f, 706f, 556f)
                lineTo(653f, 609f)
                lineTo(831f, 787f)
                close()
                moveTo(280f, 340f)
                lineTo(680f, 340f)
                lineTo(680f, 280f)
                lineTo(280f, 280f)
                lineTo(280f, 340f)
                close()
                moveTo(504.5f, 152.5f)
                quadTo(515f, 142f, 515f, 128f)
                quadTo(515f, 114f, 504.5f, 103.5f)
                quadTo(494f, 93f, 480f, 93f)
                quadTo(466f, 93f, 455.5f, 103.5f)
                quadTo(445f, 114f, 445f, 128f)
                quadTo(445f, 142f, 455.5f, 152.5f)
                quadTo(466f, 163f, 480f, 163f)
                quadTo(494f, 163f, 504.5f, 152.5f)
                close()
                moveTo(467f, 840f)
                lineTo(180f, 840f)
                quadTo(155f, 840f, 137.5f, 822.5f)
                quadTo(120f, 805f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155f, 137.5f, 137.5f)
                quadTo(155f, 120f, 180f, 120f)
                lineTo(385f, 120f)
                quadTo(390f, 85f, 417f, 62.5f)
                quadTo(444f, 40f, 480f, 40f)
                quadTo(516f, 40f, 543f, 62.5f)
                quadTo(570f, 85f, 575f, 120f)
                lineTo(780f, 120f)
                quadTo(805f, 120f, 822.5f, 137.5f)
                quadTo(840f, 155f, 840f, 180f)
                lineTo(840f, 464f)
                quadTo(798f, 453f, 756f, 463f)
                quadTo(714f, 473f, 680f, 499f)
                lineTo(680f, 450f)
                lineTo(280f, 450f)
                lineTo(280f, 510f)
                lineTo(667f, 510f)
                lineTo(557f, 620f)
                lineTo(280f, 620f)
                lineTo(280f, 680f)
                lineTo(499f, 680f)
                quadTo(473f, 714f, 464.5f, 756f)
                quadTo(456f, 798f, 467f, 840f)
                close()
            }
        }.build()
        return _Prescriptions!!
    }

@Suppress("ObjectPropertyName")
private var _Prescriptions: ImageVector? = null
