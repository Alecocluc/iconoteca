package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AddCard: ImageVector
    get() {
        if (_AddCard != null) {
            return _AddCard!!
        }
        _AddCard = ImageVector.Builder(
            name = "AddCard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 429f)
                quadTo(880f, 441.75f, 871.38f, 450.37f)
                quadTo(862.75f, 459f, 850f, 459f)
                lineTo(140f, 459f)
                lineTo(140f, 740f)
                lineTo(509f, 740f)
                quadTo(521.75f, 740f, 530.38f, 748.68f)
                quadTo(539f, 757.35f, 539f, 770.18f)
                quadTo(539f, 783f, 530.38f, 791.5f)
                quadTo(521.75f, 800f, 509f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 320f)
                lineTo(820f, 320f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 320f)
                close()
                moveTo(780f, 760f)
                lineTo(690f, 760f)
                quadTo(677.25f, 760f, 668.63f, 751.32f)
                quadTo(660f, 742.65f, 660f, 729.82f)
                quadTo(660f, 717f, 668.63f, 708.5f)
                quadTo(677.25f, 700f, 690f, 700f)
                lineTo(780f, 700f)
                lineTo(780f, 610f)
                quadTo(780f, 597.25f, 788.68f, 588.62f)
                quadTo(797.35f, 580f, 810.18f, 580f)
                quadTo(823f, 580f, 831.5f, 588.62f)
                quadTo(840f, 597.25f, 840f, 610f)
                lineTo(840f, 700f)
                lineTo(930f, 700f)
                quadTo(942.75f, 700f, 951.38f, 708.68f)
                quadTo(960f, 717.35f, 960f, 730.18f)
                quadTo(960f, 743f, 951.38f, 751.5f)
                quadTo(942.75f, 760f, 930f, 760f)
                lineTo(840f, 760f)
                lineTo(840f, 850f)
                quadTo(840f, 862.75f, 831.32f, 871.37f)
                quadTo(822.65f, 880f, 809.82f, 880f)
                quadTo(797f, 880f, 788.5f, 871.37f)
                quadTo(780f, 862.75f, 780f, 850f)
                lineTo(780f, 760f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _AddCard!!
    }

@Suppress("ObjectPropertyName")
private var _AddCard: ImageVector? = null
