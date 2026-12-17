package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FindInPage: ImageVector
    get() {
        if (_FindInPage != null) {
            return _FindInPage!!
        }
        _FindInPage = ImageVector.Builder(
            name = "FindInPage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(565f, 80f)
                quadTo(578f, 80f, 590f, 85.5f)
                quadTo(602f, 91f, 610f, 101f)
                lineTo(785f, 302f)
                quadTo(793f, 310f, 796.5f, 320f)
                quadTo(800f, 330f, 800f, 341f)
                lineTo(800f, 747f)
                quadTo(800f, 762f, 786.5f, 768f)
                quadTo(773f, 774f, 762f, 763f)
                lineTo(601f, 602f)
                quadTo(614f, 586f, 620.5f, 565f)
                quadTo(627f, 544f, 627f, 521f)
                quadTo(627f, 459f, 584.5f, 416.5f)
                quadTo(542f, 374f, 480f, 374f)
                quadTo(418f, 374f, 375.5f, 416.5f)
                quadTo(333f, 459f, 333f, 521f)
                quadTo(333f, 583f, 375.5f, 625.5f)
                quadTo(418f, 668f, 480f, 668f)
                quadTo(503f, 668f, 522.5f, 663f)
                quadTo(542f, 658f, 562f, 646f)
                lineTo(745f, 829f)
                quadTo(759f, 843f, 751.5f, 861.5f)
                quadTo(744f, 880f, 724f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(418.5f, 582.5f)
                quadTo(393f, 557f, 393f, 521f)
                quadTo(393f, 485f, 418.5f, 459.5f)
                quadTo(444f, 434f, 480f, 434f)
                quadTo(516f, 434f, 541.5f, 459.5f)
                quadTo(567f, 485f, 567f, 521f)
                quadTo(567f, 557f, 541.5f, 582.5f)
                quadTo(516f, 608f, 480f, 608f)
                quadTo(444f, 608f, 418.5f, 582.5f)
                close()
            }
        }.build()
        return _FindInPage!!
    }

@Suppress("ObjectPropertyName")
private var _FindInPage: ImageVector? = null
