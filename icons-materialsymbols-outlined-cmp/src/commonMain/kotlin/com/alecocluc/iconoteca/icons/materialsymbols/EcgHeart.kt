package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EcgHeart: ImageVector
    get() {
        if (_EcgHeart != null) {
            return _EcgHeart!!
        }
        _EcgHeart = ImageVector.Builder(
            name = "EcgHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 480f)
                close()
                moveTo(480f, 840f)
                quadTo(462f, 840f, 445.5f, 833.5f)
                quadTo(429f, 827f, 416f, 814f)
                lineTo(148f, 545f)
                quadTo(113f, 510f, 96.5f, 465f)
                quadTo(80f, 420f, 80f, 371f)
                quadTo(80f, 268f, 147f, 194f)
                quadTo(214f, 120f, 314f, 120f)
                quadTo(362f, 120f, 404.5f, 139f)
                quadTo(447f, 158f, 480f, 192f)
                quadTo(512f, 158f, 554.5f, 139f)
                quadTo(597f, 120f, 645f, 120f)
                quadTo(745f, 120f, 812.5f, 194f)
                quadTo(880f, 268f, 880f, 370f)
                quadTo(880f, 419f, 863f, 464f)
                quadTo(846f, 509f, 812f, 544f)
                lineTo(543f, 814f)
                quadTo(530f, 827f, 514f, 833.5f)
                quadTo(498f, 840f, 480f, 840f)
                close()
                moveTo(520f, 330f)
                quadTo(528f, 330f, 534f, 334f)
                quadTo(540f, 338f, 545f, 344f)
                lineTo(616f, 450f)
                lineTo(804f, 450f)
                quadTo(812f, 431f, 816f, 411f)
                quadTo(820f, 391f, 820f, 370f)
                quadTo(820f, 293f, 770f, 236.5f)
                quadTo(720f, 180f, 645f, 180f)
                quadTo(610f, 180f, 577.5f, 194.5f)
                quadTo(545f, 209f, 521f, 235f)
                lineTo(494f, 264f)
                quadTo(491f, 267f, 488f, 269f)
                quadTo(485f, 271f, 480f, 271f)
                quadTo(475f, 271f, 471.5f, 269f)
                quadTo(468f, 267f, 465f, 264f)
                lineTo(438f, 235f)
                quadTo(414f, 209f, 381.5f, 194.5f)
                quadTo(349f, 180f, 314f, 180f)
                quadTo(239f, 180f, 189.5f, 236.5f)
                quadTo(140f, 293f, 140f, 370f)
                quadTo(140f, 391f, 144f, 411f)
                quadTo(148f, 431f, 156f, 450f)
                lineTo(360f, 450f)
                quadTo(368f, 450f, 374.5f, 453.5f)
                quadTo(381f, 457f, 385f, 463f)
                lineTo(431f, 533f)
                lineTo(491f, 351f)
                quadTo(494f, 342f, 502f, 336f)
                quadTo(510f, 330f, 520f, 330f)
                close()
                moveTo(529f, 427f)
                lineTo(468f, 609f)
                quadTo(465f, 618f, 457f, 624f)
                quadTo(449f, 630f, 439f, 630f)
                quadTo(431f, 630f, 425f, 626f)
                quadTo(419f, 622f, 415f, 616f)
                lineTo(344f, 510f)
                lineTo(198f, 510f)
                lineTo(459f, 771f)
                quadTo(464f, 776f, 469f, 778f)
                quadTo(474f, 780f, 480f, 780f)
                quadTo(486f, 780f, 491f, 778f)
                quadTo(496f, 776f, 501f, 771f)
                lineTo(761f, 510f)
                lineTo(600f, 510f)
                quadTo(592f, 510f, 586f, 506f)
                quadTo(580f, 502f, 575f, 496f)
                lineTo(529f, 427f)
                close()
            }
        }.build()
        return _EcgHeart!!
    }

@Suppress("ObjectPropertyName")
private var _EcgHeart: ImageVector? = null
