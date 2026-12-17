package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Hiking: ImageVector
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
                moveTo(282f, 920f)
                lineTo(403f, 300f)
                quadTo(408f, 276f, 426f, 263f)
                quadTo(444f, 250f, 464f, 250f)
                quadTo(484f, 250f, 501.5f, 259f)
                quadTo(519f, 268f, 530f, 285f)
                lineTo(569f, 349f)
                quadTo(588f, 381f, 621.5f, 406f)
                quadTo(655f, 431f, 700f, 445f)
                lineTo(700f, 370f)
                lineTo(740f, 370f)
                lineTo(740f, 920f)
                lineTo(700f, 920f)
                lineTo(700f, 506f)
                quadTo(649f, 495f, 604f, 467f)
                quadTo(559f, 439f, 524f, 398f)
                lineTo(495f, 543f)
                lineTo(580f, 624f)
                lineTo(580f, 920f)
                lineTo(520f, 920f)
                lineTo(520f, 676f)
                lineTo(420f, 581f)
                lineTo(346f, 920f)
                lineTo(282f, 920f)
                close()
                moveTo(299f, 517f)
                lineTo(224f, 503f)
                quadTo(214f, 501f, 206.5f, 490f)
                quadTo(199f, 479f, 201f, 468f)
                lineTo(231f, 311f)
                quadTo(236f, 282f, 260f, 266.5f)
                quadTo(284f, 251f, 313f, 256f)
                lineTo(349f, 263f)
                lineTo(299f, 517f)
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
