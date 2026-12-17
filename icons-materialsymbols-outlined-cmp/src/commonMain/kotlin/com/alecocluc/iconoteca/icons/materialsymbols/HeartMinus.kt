package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HeartMinus: ImageVector
    get() {
        if (_HeartMinus != null) {
            return _HeartMinus!!
        }
        _HeartMinus = ImageVector.Builder(
            name = "HeartMinus",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 463f)
                close()
                moveTo(440f, 839f)
                lineTo(341f, 748f)
                quadTo(247f, 662f, 188.5f, 602.5f)
                quadTo(130f, 543f, 97f, 498f)
                quadTo(64f, 453f, 52f, 415f)
                quadTo(40f, 377f, 40f, 335f)
                quadTo(40f, 244f, 101f, 182f)
                quadTo(162f, 120f, 250f, 120f)
                quadTo(307f, 120f, 355.5f, 146.5f)
                quadTo(404f, 173f, 440f, 224f)
                quadTo(481f, 171f, 528f, 145.5f)
                quadTo(575f, 120f, 630f, 120f)
                quadTo(718f, 120f, 778.5f, 182f)
                quadTo(839f, 244f, 839f, 335f)
                quadTo(839f, 364f, 833.5f, 389.5f)
                quadTo(828f, 415f, 820f, 430f)
                lineTo(756f, 430f)
                quadTo(764f, 413f, 771.5f, 385.5f)
                quadTo(779f, 358f, 779f, 335f)
                quadTo(779f, 271f, 735.5f, 225.5f)
                quadTo(692f, 180f, 630f, 180f)
                quadTo(579f, 180f, 535f, 211f)
                quadTo(491f, 242f, 464f, 299f)
                lineTo(415f, 299f)
                quadTo(389f, 243f, 345f, 211.5f)
                quadTo(301f, 180f, 250f, 180f)
                quadTo(185f, 180f, 142.5f, 224f)
                quadTo(100f, 268f, 100f, 335f)
                quadTo(100f, 371f, 112.5f, 405f)
                quadTo(125f, 439f, 161.5f, 485f)
                quadTo(198f, 531f, 265f, 596f)
                quadTo(332f, 661f, 440f, 760f)
                quadTo(472f, 731f, 500.5f, 706f)
                quadTo(529f, 681f, 557f, 657f)
                lineTo(563.5f, 663.5f)
                quadTo(570f, 670f, 578f, 677.5f)
                quadTo(586f, 685f, 592.5f, 691.5f)
                lineTo(599f, 698f)
                quadTo(572f, 722f, 543f, 747f)
                quadTo(514f, 772f, 481f, 802f)
                lineTo(440f, 839f)
                close()
                moveTo(600f, 550f)
                lineTo(600f, 490f)
                lineTo(920f, 490f)
                lineTo(920f, 550f)
                lineTo(600f, 550f)
                close()
            }
        }.build()
        return _HeartMinus!!
    }

@Suppress("ObjectPropertyName")
private var _HeartMinus: ImageVector? = null
