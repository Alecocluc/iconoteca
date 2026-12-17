package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VoiceSelection: ImageVector
    get() {
        if (_VoiceSelection != null) {
            return _VoiceSelection!!
        }
        _VoiceSelection = ImageVector.Builder(
            name = "VoiceSelection",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 881f)
                lineTo(80f, 821f)
                quadTo(130f, 821f, 178.5f, 812f)
                quadTo(227f, 803f, 274f, 786f)
                quadTo(225f, 762f, 192.5f, 720f)
                quadTo(160f, 678f, 160f, 624f)
                lineTo(160f, 535f)
                lineTo(320f, 535f)
                lineTo(320f, 405f)
                lineTo(461f, 405f)
                lineTo(317f, 127f)
                lineTo(372f, 100f)
                lineTo(515f, 378f)
                quadTo(531f, 408f, 513.56f, 436.5f)
                quadTo(496.12f, 465f, 462f, 465f)
                lineTo(380f, 465f)
                lineTo(380f, 525f)
                quadTo(380f, 553.87f, 359.44f, 574.44f)
                quadTo(338.88f, 595f, 310f, 595f)
                lineTo(220f, 595f)
                lineTo(220f, 624f)
                quadTo(220f, 662f, 243.5f, 691.5f)
                quadTo(267f, 721f, 304f, 731f)
                lineTo(316f, 734f)
                quadTo(348.8f, 742.22f, 352.9f, 775.11f)
                quadTo(357f, 808f, 327f, 825f)
                quadTo(270f, 857f, 207.45f, 869f)
                quadTo(144.9f, 881f, 80f, 881f)
                close()
                moveTo(644f, 767f)
                lineTo(602f, 725f)
                quadTo(625f, 702f, 637.5f, 672.88f)
                quadTo(650f, 643.76f, 650f, 609.88f)
                quadTo(650f, 576f, 637.5f, 547f)
                quadTo(625f, 518f, 602f, 495f)
                lineTo(644f, 453f)
                quadTo(674f, 483f, 692f, 523.74f)
                quadTo(710f, 564.47f, 710f, 610.48f)
                quadTo(710f, 656.49f, 692f, 696.74f)
                quadTo(674f, 737f, 644f, 767f)
                close()
                moveTo(758f, 881f)
                lineTo(715f, 838f)
                quadTo(759f, 794f, 784.5f, 735.6f)
                quadTo(810f, 677.19f, 810f, 610f)
                quadTo(810f, 543f, 784.5f, 484.5f)
                quadTo(759f, 426f, 715f, 382f)
                lineTo(758f, 339f)
                quadTo(810f, 391f, 840f, 460.42f)
                quadTo(870f, 529.83f, 870f, 610f)
                quadTo(870f, 690f, 840f, 759.5f)
                quadTo(810f, 829f, 758f, 881f)
                close()
            }
        }.build()
        return _VoiceSelection!!
    }

@Suppress("ObjectPropertyName")
private var _VoiceSelection: ImageVector? = null
