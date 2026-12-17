package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LocalMall: ImageVector
    get() {
        if (_LocalMall != null) {
            return _LocalMall!!
        }
        _LocalMall = ImageVector.Builder(
            name = "LocalMall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 880f)
                quadTo(155.25f, 880f, 137.63f, 862.37f)
                quadTo(120f, 844.75f, 120f, 820f)
                lineTo(120f, 290f)
                quadTo(120f, 265.25f, 137.63f, 247.62f)
                quadTo(155.25f, 230f, 180f, 230f)
                lineTo(290f, 230f)
                quadTo(290f, 152f, 343.5f, 96f)
                quadTo(397f, 40f, 475f, 40f)
                quadTo(555.92f, 40f, 612.96f, 95f)
                quadTo(670f, 150f, 670f, 230f)
                lineTo(780f, 230f)
                quadTo(804.75f, 230f, 822.38f, 247.62f)
                quadTo(840f, 265.25f, 840f, 290f)
                lineTo(840f, 820f)
                quadTo(840f, 844.75f, 822.38f, 862.37f)
                quadTo(804.75f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 290f)
                lineTo(180f, 290f)
                lineTo(180f, 820f)
                close()
                moveTo(617f, 472f)
                quadTo(675f, 414f, 675f, 335f)
                lineTo(615f, 335f)
                quadTo(615f, 390f, 575f, 430f)
                quadTo(535f, 470f, 480f, 470f)
                quadTo(425f, 470f, 385f, 430f)
                quadTo(345f, 390f, 345f, 335f)
                lineTo(285f, 335f)
                quadTo(285f, 414f, 343f, 472f)
                quadTo(401f, 530f, 480f, 530f)
                quadTo(559f, 530f, 617f, 472f)
                close()
                moveTo(350f, 230f)
                lineTo(610f, 230f)
                quadTo(610f, 175f, 572.5f, 137.5f)
                quadTo(535f, 100f, 480f, 100f)
                quadTo(425f, 100f, 387.5f, 137.5f)
                quadTo(350f, 175f, 350f, 230f)
                close()
                moveTo(180f, 820f)
                lineTo(180f, 290f)
                lineTo(180f, 820f)
                close()
            }
        }.build()
        return _LocalMall!!
    }

@Suppress("ObjectPropertyName")
private var _LocalMall: ImageVector? = null
