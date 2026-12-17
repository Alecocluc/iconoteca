package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MailOff: ImageVector
    get() {
        if (_MailOff != null) {
            return _MailOff!!
        }
        _MailOff = ImageVector.Builder(
            name = "MailOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(397f, 483f)
                close()
                moveTo(563f, 477f)
                close()
                moveTo(765f, 850f)
                lineTo(714f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(220f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(76f, 162f)
                quadTo(67f, 152.93f, 67f, 140.47f)
                quadTo(67f, 128f, 76.05f, 119f)
                quadTo(85.11f, 110f, 97.55f, 110f)
                quadTo(110f, 110f, 119f, 119f)
                lineTo(808f, 808f)
                quadTo(817f, 817f, 817f, 829f)
                quadTo(817f, 841f, 807.95f, 850f)
                quadTo(798.89f, 859f, 786.45f, 859f)
                quadTo(774f, 859f, 765f, 850f)
                close()
                moveTo(880f, 220f)
                lineTo(880f, 722f)
                quadTo(880f, 737f, 870.68f, 744.5f)
                quadTo(861.36f, 752f, 850.18f, 752f)
                quadTo(839f, 752f, 829.5f, 744.32f)
                quadTo(820f, 736.63f, 820f, 722f)
                lineTo(820f, 275f)
                lineTo(560f, 446f)
                quadTo(549f, 453f, 539.58f, 449.66f)
                quadTo(530.15f, 446.32f, 525.08f, 438.16f)
                quadTo(520f, 430f, 521f, 420.5f)
                quadTo(522f, 411f, 533f, 404f)
                lineTo(816f, 220f)
                lineTo(318f, 220f)
                quadTo(303f, 220f, 295.5f, 210.68f)
                quadTo(288f, 201.36f, 288f, 190.18f)
                quadTo(288f, 179f, 295.5f, 169.5f)
                quadTo(303f, 160f, 318f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                close()
            }
        }.build()
        return _MailOff!!
    }

@Suppress("ObjectPropertyName")
private var _MailOff: ImageVector? = null
