package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ContactPhone: ImageVector
    get() {
        if (_ContactPhone != null) {
            return _ContactPhone!!
        }
        _ContactPhone = ImageVector.Builder(
            name = "ContactPhone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(59f, 840f)
                quadTo(35f, 840f, 17f, 822f)
                quadTo(-1f, 804f, -1f, 780f)
                lineTo(-1f, 180f)
                quadTo(-1f, 156f, 17f, 138f)
                quadTo(35f, 120f, 59f, 120f)
                lineTo(900f, 120f)
                quadTo(924f, 120f, 942f, 138f)
                quadTo(960f, 156f, 960f, 180f)
                lineTo(960f, 780f)
                quadTo(960f, 804f, 942f, 822f)
                quadTo(924f, 840f, 900f, 840f)
                lineTo(59f, 840f)
                close()
                moveTo(414f, 525f)
                quadTo(449f, 490f, 449f, 440f)
                quadTo(449f, 390f, 414f, 355f)
                quadTo(379f, 320f, 329f, 320f)
                quadTo(279f, 320f, 244f, 355f)
                quadTo(209f, 390f, 209f, 440f)
                quadTo(209f, 490f, 244f, 525f)
                quadTo(279f, 560f, 329f, 560f)
                quadTo(379f, 560f, 414f, 525f)
                close()
                moveTo(756f, 732f)
                lineTo(833f, 656f)
                lineTo(776f, 575f)
                lineTo(706f, 575f)
                quadTo(699f, 550f, 694.5f, 530f)
                quadTo(690f, 510f, 690f, 484f)
                quadTo(690f, 458f, 694.5f, 435.5f)
                quadTo(699f, 413f, 706f, 387f)
                lineTo(776f, 387f)
                lineTo(833f, 306f)
                lineTo(756f, 230f)
                quadTo(701f, 275f, 670.5f, 342.5f)
                quadTo(640f, 410f, 640f, 484f)
                quadTo(640f, 557f, 670.5f, 622f)
                quadTo(701f, 687f, 756f, 732f)
                close()
                moveTo(66f, 780f)
                lineTo(591f, 780f)
                quadTo(546f, 711f, 478f, 671f)
                quadTo(410f, 631f, 329f, 631f)
                quadTo(249f, 631f, 179.5f, 671f)
                quadTo(110f, 711f, 66f, 780f)
                close()
            }
        }.build()
        return _ContactPhone!!
    }

@Suppress("ObjectPropertyName")
private var _ContactPhone: ImageVector? = null
