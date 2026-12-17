package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TimerOff: ImageVector
    get() {
        if (_TimerOff != null) {
            return _TimerOff!!
        }
        _TimerOff = ImageVector.Builder(
            name = "TimerOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 879f)
                quadTo(406f, 879f, 340.5f, 850.5f)
                quadTo(275f, 822f, 226f, 773f)
                quadTo(177f, 724f, 148.5f, 658.5f)
                quadTo(120f, 593f, 120f, 519f)
                quadTo(120f, 458f, 138.5f, 403f)
                quadTo(157f, 348f, 199f, 295f)
                lineTo(78f, 174f)
                quadTo(69f, 165f, 69f, 152.5f)
                quadTo(69f, 140f, 78f, 131f)
                quadTo(87f, 122f, 99.5f, 122f)
                quadTo(112f, 122f, 121f, 131f)
                lineTo(830f, 840f)
                quadTo(839f, 849f, 839f, 861f)
                quadTo(839f, 873f, 830f, 882f)
                quadTo(821f, 891f, 808.5f, 891f)
                quadTo(796f, 891f, 787f, 882f)
                lineTo(704f, 800f)
                quadTo(656f, 838f, 600.5f, 858.5f)
                quadTo(545f, 879f, 480f, 879f)
                close()
                moveTo(390f, 100f)
                quadTo(377f, 100f, 368.5f, 91.5f)
                quadTo(360f, 83f, 360f, 70f)
                quadTo(360f, 57f, 368.5f, 48.5f)
                quadTo(377f, 40f, 390f, 40f)
                lineTo(570f, 40f)
                quadTo(583f, 40f, 591.5f, 48.5f)
                quadTo(600f, 57f, 600f, 70f)
                quadTo(600f, 83f, 591.5f, 91.5f)
                quadTo(583f, 100f, 570f, 100f)
                lineTo(390f, 100f)
                close()
                moveTo(748f, 673f)
                lineTo(510f, 435f)
                lineTo(510f, 347f)
                quadTo(510f, 334f, 501.5f, 325.5f)
                quadTo(493f, 317f, 480f, 317f)
                quadTo(467f, 317f, 458.5f, 325.5f)
                quadTo(450f, 334f, 450f, 347f)
                lineTo(450f, 375f)
                lineTo(325f, 250f)
                quadTo(311f, 236f, 314f, 217f)
                quadTo(317f, 198f, 334f, 190f)
                quadTo(368f, 174f, 405.5f, 166.5f)
                quadTo(443f, 159f, 480f, 159f)
                quadTo(548f, 159f, 606.5f, 181.5f)
                quadTo(665f, 204f, 711f, 244f)
                lineTo(741f, 214f)
                quadTo(750f, 205f, 762f, 205f)
                quadTo(774f, 205f, 783f, 214f)
                quadTo(792f, 223f, 792f, 235f)
                quadTo(792f, 247f, 783f, 256f)
                lineTo(753f, 286f)
                quadTo(798f, 335f, 819f, 394.5f)
                quadTo(840f, 454f, 840f, 519f)
                quadTo(840f, 556f, 832.5f, 593f)
                quadTo(825f, 630f, 809f, 665f)
                quadTo(801f, 682f, 781.5f, 684.5f)
                quadTo(762f, 687f, 748f, 673f)
                close()
            }
        }.build()
        return _TimerOff!!
    }

@Suppress("ObjectPropertyName")
private var _TimerOff: ImageVector? = null
