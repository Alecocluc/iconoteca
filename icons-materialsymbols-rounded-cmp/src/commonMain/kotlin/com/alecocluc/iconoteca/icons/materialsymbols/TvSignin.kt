package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TvSignin: ImageVector
    get() {
        if (_TvSignin != null) {
            return _TvSignin!!
        }
        _TvSignin = ImageVector.Builder(
            name = "TvSignin",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 822.75f, 621.38f, 831.37f)
                quadTo(612.75f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                quadTo(347.25f, 840f, 338.63f, 831.37f)
                quadTo(330f, 822.75f, 330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
                moveTo(320f, 600f)
                lineTo(640f, 600f)
                lineTo(640f, 581.28f)
                quadTo(640f, 543f, 594.5f, 518f)
                quadTo(549f, 493f, 480f, 493f)
                quadTo(411f, 493f, 365.5f, 518f)
                quadTo(320f, 543f, 320f, 581.28f)
                lineTo(320f, 600f)
                close()
                moveTo(531.5f, 404.58f)
                quadTo(553f, 383.16f, 553f, 353.08f)
                quadTo(553f, 323f, 531.58f, 301.5f)
                quadTo(510.16f, 280f, 480.08f, 280f)
                quadTo(450f, 280f, 428.5f, 301.42f)
                quadTo(407f, 322.84f, 407f, 352.92f)
                quadTo(407f, 383f, 428.42f, 404.5f)
                quadTo(449.84f, 426f, 479.92f, 426f)
                quadTo(510f, 426f, 531.5f, 404.58f)
                close()
            }
        }.build()
        return _TvSignin!!
    }

@Suppress("ObjectPropertyName")
private var _TvSignin: ImageVector? = null
