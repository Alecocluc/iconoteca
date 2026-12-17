package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ForwardToInbox: ImageVector
    get() {
        if (_ForwardToInbox != null) {
            return _ForwardToInbox!!
        }
        _ForwardToInbox = ImageVector.Builder(
            name = "ForwardToInbox",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(500f, 740f)
                quadTo(512.75f, 740f, 521.38f, 748.68f)
                quadTo(530f, 757.35f, 530f, 770.18f)
                quadTo(530f, 783f, 521.38f, 791.5f)
                quadTo(512.75f, 800f, 500f, 800f)
                lineTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 500f)
                quadTo(880f, 512.75f, 871.32f, 521.37f)
                quadTo(862.65f, 530f, 849.82f, 530f)
                quadTo(837f, 530f, 828.5f, 521.37f)
                quadTo(820f, 512.75f, 820f, 500f)
                lineTo(820f, 220f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 530f)
                lineTo(140f, 534f)
                lineTo(140f, 220f)
                close()
                moveTo(480f, 438f)
                lineTo(820f, 220f)
                lineTo(820f, 275f)
                lineTo(496f, 487f)
                quadTo(488.5f, 492f, 480.25f, 492f)
                quadTo(472f, 492f, 464f, 487f)
                lineTo(140f, 282f)
                lineTo(140f, 220f)
                lineTo(480f, 438f)
                close()
                moveTo(805f, 800f)
                lineTo(620f, 800f)
                quadTo(607.25f, 800f, 598.63f, 791.32f)
                quadTo(590f, 782.65f, 590f, 769.82f)
                quadTo(590f, 757f, 598.63f, 748.5f)
                quadTo(607.25f, 740f, 620f, 740f)
                lineTo(805f, 740f)
                lineTo(752f, 687f)
                quadTo(743f, 678f, 743.5f, 666f)
                quadTo(744f, 654f, 753f, 644.61f)
                quadTo(762f, 636f, 774f, 636f)
                quadTo(786f, 636f, 795f, 645f)
                lineTo(899f, 749f)
                quadTo(904f, 754f, 906f, 759.09f)
                quadTo(908f, 764.18f, 908f, 770f)
                quadTo(908f, 775f, 906f, 780.5f)
                quadTo(904f, 786f, 899f, 791f)
                lineTo(795f, 895f)
                quadTo(786f, 904f, 774f, 904f)
                quadTo(762f, 904f, 753f, 895f)
                quadTo(744f, 886f, 744.5f, 874f)
                quadTo(745f, 862f, 753f, 853f)
                lineTo(805f, 800f)
                close()
            }
        }.build()
        return _ForwardToInbox!!
    }

@Suppress("ObjectPropertyName")
private var _ForwardToInbox: ImageVector? = null
