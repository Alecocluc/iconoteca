package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MailShield: ImageVector
    get() {
        if (_MailShield != null) {
            return _MailShield!!
        }
        _MailShield = ImageVector.Builder(
            name = "MailShield",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 740f)
                lineTo(140f, 466f)
                lineTo(140f, 493f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(480f, 433f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(480f, 433f)
                close()
                moveTo(80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 197f, 98f, 178.5f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(843f, 160f, 861.5f, 178.5f)
                quadTo(880f, 197f, 880f, 220f)
                lineTo(880f, 523f)
                lineTo(820f, 493f)
                lineTo(820f, 280f)
                lineTo(480f, 497f)
                lineTo(140f, 280f)
                lineTo(140f, 740f)
                lineTo(554f, 740f)
                quadTo(556f, 755f, 559f, 770.5f)
                quadTo(562f, 786f, 567f, 800f)
                lineTo(143f, 800f)
                quadTo(118f, 800f, 99f, 781.5f)
                quadTo(80f, 763f, 80f, 740f)
                close()
                moveTo(766f, 920f)
                quadTo(695f, 902f, 653.5f, 842f)
                quadTo(612f, 782f, 612f, 708f)
                lineTo(612f, 610f)
                lineTo(766f, 533f)
                lineTo(920f, 610f)
                lineTo(920f, 708f)
                quadTo(920f, 782f, 878.5f, 842f)
                quadTo(837f, 902f, 766f, 920f)
                close()
                moveTo(766f, 860f)
                quadTo(810f, 839f, 835f, 798f)
                quadTo(860f, 757f, 860f, 708f)
                lineTo(860f, 647f)
                lineTo(766f, 600f)
                lineTo(766f, 860f)
                close()
            }
        }.build()
        return _MailShield!!
    }

@Suppress("ObjectPropertyName")
private var _MailShield: ImageVector? = null
