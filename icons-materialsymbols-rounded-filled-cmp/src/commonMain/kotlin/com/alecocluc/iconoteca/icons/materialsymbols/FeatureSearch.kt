package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FeatureSearch: ImageVector
    get() {
        if (_FeatureSearch != null) {
            return _FeatureSearch!!
        }
        _FeatureSearch = ImageVector.Builder(
            name = "FeatureSearch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(621f, 428f)
                quadTo(549f, 428f, 498f, 377f)
                quadTo(447f, 326f, 447f, 254f)
                quadTo(447f, 182f, 498f, 131f)
                quadTo(549f, 80f, 621f, 80f)
                quadTo(693f, 80f, 744f, 131f)
                quadTo(795f, 182f, 795f, 254f)
                quadTo(795f, 281f, 786.5f, 307f)
                quadTo(778f, 333f, 764f, 354f)
                lineTo(875f, 465f)
                quadTo(884f, 474f, 884f, 486f)
                quadTo(884f, 498f, 875f, 507f)
                quadTo(866f, 516f, 853.5f, 516f)
                quadTo(841f, 516f, 832f, 507f)
                lineTo(720f, 396f)
                quadTo(697f, 413f, 672f, 420.5f)
                quadTo(647f, 428f, 621f, 428f)
                close()
                moveTo(702f, 335f)
                quadTo(735f, 302f, 735f, 254f)
                quadTo(735f, 206f, 702f, 173f)
                quadTo(669f, 140f, 621f, 140f)
                quadTo(573f, 140f, 540f, 173f)
                quadTo(507f, 206f, 507f, 254f)
                quadTo(507f, 302f, 540f, 335f)
                quadTo(573f, 368f, 621f, 368f)
                quadTo(669f, 368f, 702f, 335f)
                close()
                moveTo(137f, 880f)
                quadTo(113f, 880f, 95f, 862f)
                quadTo(77f, 844f, 77f, 820f)
                lineTo(77f, 230f)
                quadTo(77f, 206f, 95f, 188f)
                quadTo(113f, 170f, 137f, 170f)
                lineTo(340f, 170f)
                quadTo(353f, 170f, 360.5f, 181f)
                quadTo(368f, 192f, 365f, 205f)
                quadTo(363f, 215f, 362.5f, 224f)
                quadTo(362f, 233f, 362f, 244f)
                quadTo(362f, 357f, 433f, 421.5f)
                quadTo(504f, 486f, 619f, 486f)
                quadTo(636f, 486f, 652.5f, 484.5f)
                quadTo(669f, 483f, 687f, 480f)
                lineTo(769f, 561f)
                quadTo(777f, 569f, 782f, 580.5f)
                quadTo(787f, 592f, 787f, 604f)
                lineTo(787f, 820f)
                quadTo(787f, 844f, 769f, 862f)
                quadTo(751f, 880f, 727f, 880f)
                lineTo(137f, 880f)
                close()
            }
        }.build()
        return _FeatureSearch!!
    }

@Suppress("ObjectPropertyName")
private var _FeatureSearch: ImageVector? = null
