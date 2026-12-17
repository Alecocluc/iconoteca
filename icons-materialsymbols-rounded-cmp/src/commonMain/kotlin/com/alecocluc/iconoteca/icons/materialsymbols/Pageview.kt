package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Pageview: ImageVector
    get() {
        if (_Pageview != null) {
            return _Pageview!!
        }
        _Pageview = ImageVector.Builder(
            name = "Pageview",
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
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(798f, 800f)
                quadTo(780f, 800f, 763f, 792.5f)
                quadTo(746f, 785f, 729f, 768f)
                lineTo(557f, 593f)
                quadTo(536f, 611f, 512f, 619f)
                quadTo(488f, 627f, 461f, 627f)
                quadTo(391f, 627f, 340.5f, 578f)
                quadTo(290f, 529f, 290f, 457.5f)
                quadTo(290f, 386f, 340.5f, 337.5f)
                quadTo(391f, 289f, 461f, 289f)
                quadTo(531f, 289f, 579.5f, 337.5f)
                quadTo(628f, 386f, 628f, 458f)
                quadTo(628f, 483.2f, 620.5f, 505.6f)
                quadTo(613f, 528f, 599f, 550f)
                lineTo(785f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(603f, 740f)
                quadTo(617.5f, 740f, 624.75f, 749.32f)
                quadTo(632f, 758.64f, 632f, 769.82f)
                quadTo(632f, 781f, 624.75f, 790.5f)
                quadTo(617.5f, 800f, 603f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(537.5f, 536f)
                quadTo(568f, 505f, 568f, 457.5f)
                quadTo(568f, 410f, 537.5f, 379.5f)
                quadTo(507f, 349f, 461f, 349f)
                quadTo(415f, 349f, 382.5f, 379.5f)
                quadTo(350f, 410f, 350f, 457.5f)
                quadTo(350f, 505f, 382.5f, 536f)
                quadTo(415f, 567f, 461f, 567f)
                quadTo(507f, 567f, 537.5f, 536f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _Pageview!!
    }

@Suppress("ObjectPropertyName")
private var _Pageview: ImageVector? = null
