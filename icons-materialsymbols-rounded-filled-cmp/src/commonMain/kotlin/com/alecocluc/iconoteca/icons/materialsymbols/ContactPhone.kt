package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ContactPhone: ImageVector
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
                moveTo(66f, 780f)
                lineTo(591f, 780f)
                quadTo(546f, 711f, 478f, 671f)
                quadTo(410f, 631f, 329f, 631f)
                quadTo(249f, 631f, 179.5f, 671f)
                quadTo(110f, 711f, 66f, 780f)
                close()
                moveTo(690f, 484f)
                quadTo(690f, 458f, 694.5f, 435.5f)
                quadTo(699f, 413f, 706f, 387f)
                lineTo(760f, 387f)
                quadTo(768f, 387f, 774f, 383.5f)
                quadTo(780f, 380f, 785f, 374f)
                lineTo(818f, 327f)
                quadTo(824f, 318f, 823.5f, 307f)
                quadTo(823f, 296f, 815f, 288f)
                lineTo(777f, 251f)
                quadTo(768f, 242f, 756f, 242f)
                quadTo(744f, 242f, 735f, 251f)
                quadTo(688f, 298f, 664f, 358f)
                quadTo(640f, 418f, 640f, 484f)
                quadTo(640f, 550f, 664f, 608f)
                quadTo(688f, 666f, 735f, 711f)
                quadTo(744f, 719f, 756f, 719f)
                quadTo(768f, 719f, 777f, 711f)
                lineTo(815f, 674f)
                quadTo(823f, 666f, 823.5f, 655f)
                quadTo(824f, 644f, 818f, 635f)
                lineTo(785f, 588f)
                quadTo(780f, 582f, 774f, 578.5f)
                quadTo(768f, 575f, 760f, 575f)
                lineTo(706f, 575f)
                quadTo(699f, 550f, 694.5f, 530f)
                quadTo(690f, 510f, 690f, 484f)
                close()
            }
        }.build()
        return _ContactPhone!!
    }

@Suppress("ObjectPropertyName")
private var _ContactPhone: ImageVector? = null
