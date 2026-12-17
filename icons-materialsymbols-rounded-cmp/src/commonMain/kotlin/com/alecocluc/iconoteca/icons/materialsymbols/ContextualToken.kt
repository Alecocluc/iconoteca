package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ContextualToken: ImageVector
    get() {
        if (_ContextualToken != null) {
            return _ContextualToken!!
        }
        _ContextualToken = ImageVector.Builder(
            name = "ContextualToken",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(274f, 635f)
                lineTo(480f, 635f)
                quadTo(492.75f, 635f, 501.38f, 626.37f)
                quadTo(510f, 617.75f, 510f, 605f)
                lineTo(510f, 563f)
                quadTo(510f, 550.25f, 501.38f, 541.62f)
                quadTo(492.75f, 533f, 480f, 533f)
                lineTo(274f, 533f)
                quadTo(261.25f, 533f, 252.63f, 541.62f)
                quadTo(244f, 550.25f, 244f, 563f)
                lineTo(244f, 605f)
                quadTo(244f, 617.75f, 252.63f, 626.37f)
                quadTo(261.25f, 635f, 274f, 635f)
                close()
                moveTo(644f, 635f)
                lineTo(686f, 635f)
                quadTo(698.75f, 635f, 707.38f, 626.37f)
                quadTo(716f, 617.75f, 716f, 605f)
                lineTo(716f, 356f)
                quadTo(716f, 343.25f, 707.38f, 334.62f)
                quadTo(698.75f, 326f, 686f, 326f)
                lineTo(644f, 326f)
                quadTo(631.25f, 326f, 622.63f, 334.62f)
                quadTo(614f, 343.25f, 614f, 356f)
                lineTo(614f, 605f)
                quadTo(614f, 617.75f, 622.63f, 626.37f)
                quadTo(631.25f, 635f, 644f, 635f)
                close()
                moveTo(274f, 428f)
                lineTo(480f, 428f)
                quadTo(492.75f, 428f, 501.38f, 419.37f)
                quadTo(510f, 410.75f, 510f, 398f)
                lineTo(510f, 356f)
                quadTo(510f, 343.25f, 501.38f, 334.62f)
                quadTo(492.75f, 326f, 480f, 326f)
                lineTo(274f, 326f)
                quadTo(261.25f, 326f, 252.63f, 334.62f)
                quadTo(244f, 343.25f, 244f, 356f)
                lineTo(244f, 398f)
                quadTo(244f, 410.75f, 252.63f, 419.37f)
                quadTo(261.25f, 428f, 274f, 428f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _ContextualToken!!
    }

@Suppress("ObjectPropertyName")
private var _ContextualToken: ImageVector? = null
