package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocalMall: ImageVector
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
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 290f)
                quadTo(120f, 266f, 138f, 248f)
                quadTo(156f, 230f, 180f, 230f)
                lineTo(290f, 230f)
                quadTo(290f, 151f, 343f, 95.5f)
                quadTo(396f, 40f, 475f, 40f)
                quadTo(554f, 40f, 612f, 95.5f)
                quadTo(670f, 151f, 670f, 230f)
                lineTo(780f, 230f)
                quadTo(804f, 230f, 822f, 248f)
                quadTo(840f, 266f, 840f, 290f)
                lineTo(840f, 820f)
                quadTo(840f, 844f, 822f, 862f)
                quadTo(804f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(350f, 230f)
                lineTo(610f, 230f)
                quadTo(610f, 175f, 572.5f, 137.5f)
                quadTo(535f, 100f, 480f, 100f)
                quadTo(425f, 100f, 387.5f, 137.5f)
                quadTo(350f, 175f, 350f, 230f)
                close()
                moveTo(480f, 530f)
                quadTo(553f, 530f, 613f, 478.5f)
                quadTo(673f, 427f, 673f, 363f)
                quadTo(673f, 352f, 664f, 343.5f)
                quadTo(655f, 335f, 642f, 335f)
                quadTo(631f, 335f, 622.5f, 342.5f)
                quadTo(614f, 350f, 612f, 362f)
                quadTo(602f, 409f, 564.5f, 439.5f)
                quadTo(527f, 470f, 480f, 470f)
                quadTo(433f, 470f, 395.5f, 439.5f)
                quadTo(358f, 409f, 348f, 362f)
                quadTo(346f, 350f, 337f, 342.5f)
                quadTo(328f, 335f, 317f, 335f)
                quadTo(305f, 335f, 296f, 343.5f)
                quadTo(287f, 352f, 287f, 363f)
                quadTo(287f, 427f, 346.5f, 478.5f)
                quadTo(406f, 530f, 480f, 530f)
                close()
            }
        }.build()
        return _LocalMall!!
    }

@Suppress("ObjectPropertyName")
private var _LocalMall: ImageVector? = null
