package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TimerOff: ImageVector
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
                moveTo(784f, 709f)
                lineTo(741f, 666f)
                quadTo(758f, 638f, 769f, 600f)
                quadTo(780f, 562f, 780f, 519f)
                quadTo(780f, 394f, 692.5f, 306.5f)
                quadTo(605f, 219f, 480f, 219f)
                quadTo(438f, 219f, 399.5f, 229.5f)
                quadTo(361f, 240f, 333f, 258f)
                lineTo(289f, 214f)
                quadTo(331f, 187f, 380.5f, 173f)
                quadTo(430f, 159f, 480f, 159f)
                quadTo(548f, 159f, 606.5f, 181.5f)
                quadTo(665f, 204f, 711f, 244f)
                lineTo(762f, 193f)
                lineTo(804f, 235f)
                lineTo(753f, 286f)
                quadTo(798f, 335f, 819f, 394.5f)
                quadTo(840f, 454f, 840f, 519f)
                quadTo(840f, 569f, 826.5f, 617.5f)
                quadTo(813f, 666f, 784f, 709f)
                close()
                moveTo(510f, 435f)
                lineTo(510f, 317f)
                lineTo(450f, 317f)
                lineTo(450f, 375f)
                lineTo(510f, 435f)
                close()
                moveTo(808f, 904f)
                lineTo(704f, 800f)
                quadTo(656f, 838f, 600.5f, 858.5f)
                quadTo(545f, 879f, 480f, 879f)
                quadTo(406f, 879f, 340.5f, 850.5f)
                quadTo(275f, 822f, 226f, 773f)
                quadTo(177f, 724f, 148.5f, 658.5f)
                quadTo(120f, 593f, 120f, 519f)
                quadTo(120f, 458f, 138.5f, 403f)
                quadTo(157f, 348f, 199f, 295f)
                lineTo(57f, 153f)
                lineTo(100f, 110f)
                lineTo(851f, 861f)
                lineTo(808f, 904f)
                close()
                moveTo(480f, 819f)
                quadTo(532f, 819f, 578.5f, 803f)
                quadTo(625f, 787f, 664f, 756f)
                lineTo(243f, 335f)
                quadTo(212f, 373f, 196f, 421f)
                quadTo(180f, 469f, 180f, 519f)
                quadTo(180f, 644f, 267.5f, 731.5f)
                quadTo(355f, 819f, 480f, 819f)
                close()
                moveTo(360f, 100f)
                lineTo(360f, 40f)
                lineTo(600f, 40f)
                lineTo(600f, 100f)
                lineTo(360f, 100f)
                close()
                moveTo(454f, 545f)
                close()
                moveTo(537f, 462f)
                close()
            }
        }.build()
        return _TimerOff!!
    }

@Suppress("ObjectPropertyName")
private var _TimerOff: ImageVector? = null
