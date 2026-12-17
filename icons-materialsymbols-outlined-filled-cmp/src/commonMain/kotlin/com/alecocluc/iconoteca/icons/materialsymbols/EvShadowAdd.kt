package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EvShadowAdd: ImageVector
    get() {
        if (_EvShadowAdd != null) {
            return _EvShadowAdd!!
        }
        _EvShadowAdd = ImageVector.Builder(
            name = "EvShadowAdd",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(700f, 870f)
                lineTo(700f, 750f)
                lineTo(580f, 750f)
                lineTo(580f, 690f)
                lineTo(700f, 690f)
                lineTo(700f, 570f)
                lineTo(760f, 570f)
                lineTo(760f, 690f)
                lineTo(880f, 690f)
                lineTo(880f, 750f)
                lineTo(760f, 750f)
                lineTo(760f, 870f)
                lineTo(700f, 870f)
                close()
                moveTo(480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 496f, 878.5f, 511.5f)
                quadTo(877f, 527f, 875f, 542f)
                quadTo(845f, 517f, 808.54f, 503.5f)
                quadTo(772.07f, 490f, 730f, 490f)
                quadTo(634f, 490f, 567f, 556.5f)
                quadTo(500f, 623f, 500f, 719f)
                quadTo(500f, 763.63f, 515.5f, 802.32f)
                quadTo(531f, 841f, 558f, 872f)
                quadTo(538.5f, 876f, 519f, 878f)
                quadTo(499.5f, 880f, 480f, 880f)
                close()
                moveTo(140f, 479.5f)
                quadTo(140f, 620f, 237f, 718.5f)
                quadTo(334f, 817f, 473.81f, 820f)
                lineTo(475f, 820f)
                quadTo(389f, 766f, 337f, 677.5f)
                quadTo(285f, 589f, 285f, 480f)
                quadTo(285f, 371f, 337.5f, 282.5f)
                quadTo(390f, 194f, 476f, 140f)
                quadTo(336f, 142f, 238f, 240.5f)
                quadTo(140f, 339f, 140f, 479.5f)
                close()
            }
        }.build()
        return _EvShadowAdd!!
    }

@Suppress("ObjectPropertyName")
private var _EvShadowAdd: ImageVector? = null
