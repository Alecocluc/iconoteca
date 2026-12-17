package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Payments: ImageVector
    get() {
        if (_Payments != null) {
            return _Payments!!
        }
        _Payments = ImageVector.Builder(
            name = "Payments",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 800f)
                quadTo(75.25f, 800f, 57.63f, 782.37f)
                quadTo(40f, 764.75f, 40f, 740f)
                lineTo(40f, 310f)
                quadTo(40f, 297.25f, 48.68f, 288.62f)
                quadTo(57.35f, 280f, 70.18f, 280f)
                quadTo(83f, 280f, 91.5f, 288.62f)
                quadTo(100f, 297.25f, 100f, 310f)
                lineTo(100f, 740f)
                lineTo(770f, 740f)
                quadTo(782.75f, 740f, 791.38f, 748.68f)
                quadTo(800f, 757.35f, 800f, 770.18f)
                quadTo(800f, 783f, 791.38f, 791.5f)
                quadTo(782.75f, 800f, 770f, 800f)
                lineTo(100f, 800f)
                close()
                moveTo(220f, 680f)
                quadTo(195.25f, 680f, 177.63f, 662.37f)
                quadTo(160f, 644.75f, 160f, 620f)
                lineTo(160f, 220f)
                quadTo(160f, 195.25f, 177.63f, 177.62f)
                quadTo(195.25f, 160f, 220f, 160f)
                lineTo(860f, 160f)
                quadTo(884.75f, 160f, 902.38f, 177.62f)
                quadTo(920f, 195.25f, 920f, 220f)
                lineTo(920f, 620f)
                quadTo(920f, 644.75f, 902.38f, 662.37f)
                quadTo(884.75f, 680f, 860f, 680f)
                lineTo(220f, 680f)
                close()
                moveTo(320f, 620f)
                quadTo(320f, 578f, 291f, 549f)
                quadTo(262f, 520f, 220f, 520f)
                lineTo(220f, 620f)
                lineTo(320f, 620f)
                close()
                moveTo(760f, 620f)
                lineTo(860f, 620f)
                lineTo(860f, 520f)
                quadTo(818f, 520f, 789f, 549f)
                quadTo(760f, 578f, 760f, 620f)
                close()
                moveTo(540f, 540f)
                quadTo(590f, 540f, 625f, 505f)
                quadTo(660f, 470f, 660f, 420f)
                quadTo(660f, 370f, 625f, 335f)
                quadTo(590f, 300f, 540f, 300f)
                quadTo(490f, 300f, 455f, 335f)
                quadTo(420f, 370f, 420f, 420f)
                quadTo(420f, 470f, 455f, 505f)
                quadTo(490f, 540f, 540f, 540f)
                close()
                moveTo(220f, 320f)
                quadTo(262f, 320f, 291f, 291f)
                quadTo(320f, 262f, 320f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 320f)
                close()
                moveTo(860f, 320f)
                lineTo(860f, 220f)
                lineTo(760f, 220f)
                quadTo(760f, 262f, 789f, 291f)
                quadTo(818f, 320f, 860f, 320f)
                close()
            }
        }.build()
        return _Payments!!
    }

@Suppress("ObjectPropertyName")
private var _Payments: ImageVector? = null
