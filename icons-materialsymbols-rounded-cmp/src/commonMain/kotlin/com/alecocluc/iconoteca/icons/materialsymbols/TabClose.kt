package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TabClose: ImageVector
    get() {
        if (_TabClose != null) {
            return _TabClose!!
        }
        _TabClose = ImageVector.Builder(
            name = "TabClose",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 760f)
                quadTo(236f, 760f, 218f, 742f)
                quadTo(200f, 724f, 200f, 700f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(260f, 760f)
                close()
                moveTo(260f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 140f)
                lineTo(260f, 140f)
                lineTo(260f, 700f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 230f)
                quadTo(80f, 217.25f, 88.68f, 208.62f)
                quadTo(97.35f, 200f, 110.18f, 200f)
                quadTo(123f, 200f, 131.5f, 208.62f)
                quadTo(140f, 217.25f, 140f, 230f)
                lineTo(140f, 820f)
                lineTo(730f, 820f)
                quadTo(742.75f, 820f, 751.38f, 828.68f)
                quadTo(760f, 837.35f, 760f, 850.18f)
                quadTo(760f, 863f, 751.38f, 871.5f)
                quadTo(742.75f, 880f, 730f, 880f)
                lineTo(140f, 880f)
                close()
                moveTo(260f, 140f)
                lineTo(260f, 700f)
                lineTo(260f, 140f)
                close()
                moveTo(477f, 525f)
                lineTo(540f, 462f)
                lineTo(603f, 525f)
                quadTo(612f, 534f, 624f, 534f)
                quadTo(636f, 534f, 645f, 525f)
                quadTo(654f, 516f, 654f, 504f)
                quadTo(654f, 492f, 645f, 483f)
                lineTo(582f, 420f)
                lineTo(645f, 357f)
                quadTo(654f, 348f, 654f, 336f)
                quadTo(654f, 324f, 645f, 315f)
                quadTo(636f, 306f, 624f, 306f)
                quadTo(612f, 306f, 603f, 315f)
                lineTo(540f, 378f)
                lineTo(477f, 315f)
                quadTo(468f, 306f, 456f, 306f)
                quadTo(444f, 306f, 435f, 315f)
                quadTo(426f, 324f, 426f, 336f)
                quadTo(426f, 348f, 435f, 357f)
                lineTo(498f, 420f)
                lineTo(435f, 483f)
                quadTo(426f, 492f, 426f, 504f)
                quadTo(426f, 516f, 435f, 525f)
                quadTo(444f, 534f, 456f, 534f)
                quadTo(468f, 534f, 477f, 525f)
                close()
            }
        }.build()
        return _TabClose!!
    }

@Suppress("ObjectPropertyName")
private var _TabClose: ImageVector? = null
