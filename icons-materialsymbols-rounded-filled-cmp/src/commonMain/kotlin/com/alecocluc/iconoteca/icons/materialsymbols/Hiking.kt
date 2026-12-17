package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Hiking: ImageVector
    get() {
        if (_Hiking != null) {
            return _Hiking!!
        }
        _Hiking = ImageVector.Builder(
            name = "Hiking",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(420f, 581f)
                lineTo(351f, 895f)
                quadTo(349f, 906f, 340f, 913f)
                quadTo(331f, 920f, 320f, 920f)
                quadTo(305f, 920f, 295.5f, 908.5f)
                quadTo(286f, 897f, 289f, 883f)
                lineTo(403f, 300f)
                quadTo(408f, 276f, 426f, 263f)
                quadTo(444f, 250f, 464f, 250f)
                quadTo(484f, 250f, 501.5f, 259f)
                quadTo(519f, 268f, 530f, 285f)
                lineTo(569f, 349f)
                quadTo(588f, 381f, 621.5f, 406f)
                quadTo(655f, 431f, 700f, 445f)
                lineTo(700f, 390f)
                quadTo(700f, 382f, 706f, 376f)
                quadTo(712f, 370f, 720f, 370f)
                quadTo(728f, 370f, 734f, 376f)
                quadTo(740f, 382f, 740f, 390f)
                lineTo(740f, 900f)
                quadTo(740f, 908f, 734f, 914f)
                quadTo(728f, 920f, 720f, 920f)
                quadTo(712f, 920f, 706f, 914f)
                quadTo(700f, 908f, 700f, 900f)
                lineTo(700f, 506f)
                quadTo(649f, 495f, 604f, 467f)
                quadTo(559f, 439f, 524f, 398f)
                lineTo(495f, 543f)
                lineTo(571f, 615f)
                quadTo(576f, 620f, 578f, 625.5f)
                quadTo(580f, 631f, 580f, 637f)
                lineTo(580f, 890f)
                quadTo(580f, 903f, 571.5f, 911.5f)
                quadTo(563f, 920f, 550f, 920f)
                quadTo(537f, 920f, 528.5f, 911.5f)
                quadTo(520f, 903f, 520f, 890f)
                lineTo(520f, 676f)
                lineTo(420f, 581f)
                close()
                moveTo(270f, 512f)
                lineTo(224f, 503f)
                quadTo(212f, 501f, 205.5f, 490.5f)
                quadTo(199f, 480f, 201f, 468f)
                lineTo(231f, 311f)
                quadTo(236f, 282f, 262f, 266.5f)
                quadTo(288f, 251f, 319f, 257f)
                quadTo(331f, 259f, 338f, 270f)
                quadTo(345f, 281f, 343f, 293f)
                lineTo(305f, 488f)
                quadTo(303f, 500f, 292.5f, 507f)
                quadTo(282f, 514f, 270f, 512f)
                close()
                moveTo(478.5f, 184.5f)
                quadTo(457f, 163f, 457f, 133f)
                quadTo(457f, 103f, 478.5f, 81.5f)
                quadTo(500f, 60f, 530f, 60f)
                quadTo(560f, 60f, 581.5f, 81.5f)
                quadTo(603f, 103f, 603f, 133f)
                quadTo(603f, 163f, 581.5f, 184.5f)
                quadTo(560f, 206f, 530f, 206f)
                quadTo(500f, 206f, 478.5f, 184.5f)
                close()
            }
        }.build()
        return _Hiking!!
    }

@Suppress("ObjectPropertyName")
private var _Hiking: ImageVector? = null
