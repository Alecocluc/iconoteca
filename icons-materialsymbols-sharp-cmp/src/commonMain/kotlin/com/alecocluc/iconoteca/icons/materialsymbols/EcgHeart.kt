package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EcgHeart: ImageVector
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
                moveTo(148f, 545f)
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
                lineTo(479f, 878f)
                lineTo(148f, 545f)
                close()
                moveTo(314f, 180f)
                quadTo(239.43f, 180f, 189.71f, 236.44f)
                quadTo(140f, 292.88f, 140f, 370f)
                quadTo(140f, 390.72f, 144f, 410.86f)
                quadTo(148f, 431f, 156f, 450f)
                lineTo(375f, 450f)
                lineTo(431f, 533f)
                lineTo(500f, 315f)
                lineTo(526f, 315f)
                lineTo(617f, 450f)
                lineTo(804.21f, 450f)
                quadTo(812.11f, 430.57f, 816.05f, 410.57f)
                quadTo(820f, 390.57f, 820f, 370f)
                quadTo(820f, 293f, 770.05f, 236.5f)
                quadTo(720.11f, 180f, 645.19f, 180f)
                quadTo(610f, 180f, 577.5f, 194.5f)
                quadTo(545f, 209f, 521f, 235f)
                lineTo(490.24f, 268f)
                lineTo(469f, 268f)
                lineTo(438f, 235f)
                quadTo(413.73f, 209.18f, 381.36f, 194.59f)
                quadTo(349f, 180f, 314f, 180f)
                close()
                moveTo(480f, 792f)
                lineTo(761f, 510f)
                lineTo(584.87f, 510f)
                lineTo(529f, 427f)
                lineTo(459f, 644f)
                lineTo(434f, 644f)
                lineTo(343f, 510f)
                lineTo(198f, 510f)
                lineTo(480f, 792f)
                close()
                moveTo(480f, 486f)
                close()
            }
        }.build()
        return _EcgHeart!!
    }

@Suppress("ObjectPropertyName")
private var _EcgHeart: ImageVector? = null
