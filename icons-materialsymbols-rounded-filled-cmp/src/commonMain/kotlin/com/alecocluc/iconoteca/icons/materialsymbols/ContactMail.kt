package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ContactMail: ImageVector
    get() {
        if (_ContactMail != null) {
            return _ContactMail!!
        }
        _ContactMail = ImageVector.Builder(
            name = "ContactMail",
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
                moveTo(592f, 436f)
                lineTo(800f, 436f)
                quadTo(813f, 436f, 821.5f, 427.5f)
                quadTo(830f, 419f, 830f, 406f)
                lineTo(830f, 280f)
                quadTo(830f, 267f, 821.5f, 258.5f)
                quadTo(813f, 250f, 800f, 250f)
                lineTo(592f, 250f)
                quadTo(579f, 250f, 570.5f, 258.5f)
                quadTo(562f, 267f, 562f, 280f)
                lineTo(562f, 406f)
                quadTo(562f, 419f, 570.5f, 427.5f)
                quadTo(579f, 436f, 592f, 436f)
                close()
                moveTo(696f, 359f)
                lineTo(775f, 299f)
                quadTo(783f, 293f, 791.5f, 297.5f)
                quadTo(800f, 302f, 800f, 312f)
                quadTo(800f, 313f, 794f, 325f)
                lineTo(715f, 385f)
                quadTo(707f, 391f, 697f, 391f)
                quadTo(687f, 391f, 679f, 385f)
                lineTo(598f, 325f)
                quadTo(596f, 323f, 592f, 312f)
                quadTo(592f, 302f, 601f, 297.5f)
                quadTo(610f, 293f, 618f, 299f)
                lineTo(696f, 359f)
                close()
            }
        }.build()
        return _ContactMail!!
    }

@Suppress("ObjectPropertyName")
private var _ContactMail: ImageVector? = null
