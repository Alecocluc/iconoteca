package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SendMoney: ImageVector
    get() {
        if (_SendMoney != null) {
            return _SendMoney!!
        }
        _SendMoney = ImageVector.Builder(
            name = "SendMoney",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 786f)
                quadTo(120f, 754f, 60f, 667.5f)
                quadTo(0f, 581f, 0f, 480f)
                quadTo(0f, 379f, 60f, 292.5f)
                quadTo(120f, 206f, 228f, 174f)
                lineTo(228f, 236f)
                quadTo(154f, 262f, 107f, 329f)
                quadTo(60f, 396f, 60f, 480f)
                quadTo(60f, 564f, 107f, 630.5f)
                quadTo(154f, 697f, 228f, 724f)
                lineTo(228f, 786f)
                close()
                moveTo(560f, 800f)
                quadTo(429f, 800f, 334.5f, 705.5f)
                quadTo(240f, 611f, 240f, 480f)
                quadTo(240f, 349f, 334.5f, 254.5f)
                quadTo(429f, 160f, 560f, 160f)
                quadTo(613f, 160f, 667.5f, 179f)
                quadTo(722f, 198f, 765f, 238f)
                lineTo(725f, 279f)
                quadTo(690f, 250f, 646f, 235f)
                quadTo(602f, 220f, 560f, 220f)
                quadTo(453f, 220f, 376.5f, 296.5f)
                quadTo(300f, 373f, 300f, 480f)
                quadTo(300f, 587f, 376.5f, 663.5f)
                quadTo(453f, 740f, 560f, 740f)
                quadTo(602f, 740f, 646f, 725.5f)
                quadTo(690f, 711f, 725f, 682f)
                lineTo(765f, 722f)
                quadTo(722f, 762f, 667.5f, 781f)
                quadTo(613f, 800f, 560f, 800f)
                close()
                moveTo(807f, 631f)
                lineTo(764f, 588f)
                lineTo(847f, 505f)
                lineTo(523f, 505f)
                lineTo(523f, 451f)
                lineTo(847f, 451f)
                lineTo(764f, 368f)
                lineTo(807f, 325f)
                lineTo(960f, 478f)
                lineTo(807f, 631f)
                close()
            }
        }.build()
        return _SendMoney!!
    }

@Suppress("ObjectPropertyName")
private var _SendMoney: ImageVector? = null
