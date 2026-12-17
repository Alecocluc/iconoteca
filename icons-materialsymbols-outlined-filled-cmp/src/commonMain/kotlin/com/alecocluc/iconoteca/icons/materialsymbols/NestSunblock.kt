package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestSunblock: ImageVector
    get() {
        if (_NestSunblock != null) {
            return _NestSunblock!!
        }
        _NestSunblock = ImageVector.Builder(
            name = "NestSunblock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 280f)
                lineTo(80f, 160f)
                lineTo(140f, 160f)
                lineTo(140f, 280f)
                lineTo(80f, 280f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 680f)
                lineTo(140f, 680f)
                lineTo(140f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(283f, 360f)
                lineTo(240f, 317f)
                lineTo(325f, 232f)
                lineTo(368f, 275f)
                lineTo(283f, 360f)
                close()
                moveTo(325f, 728f)
                lineTo(240f, 643f)
                lineTo(283f, 600f)
                lineTo(368f, 685f)
                lineTo(325f, 728f)
                close()
                moveTo(320f, 510f)
                lineTo(320f, 450f)
                lineTo(590f, 450f)
                lineTo(502f, 333f)
                lineTo(550f, 297f)
                lineTo(674f, 462f)
                quadTo(685f, 477f, 677f, 493.5f)
                quadTo(669f, 510f, 650f, 510f)
                lineTo(320f, 510f)
                close()
                moveTo(830f, 760f)
                quadTo(810f, 760f, 795f, 745f)
                quadTo(780f, 730f, 780f, 710f)
                lineTo(780f, 250f)
                quadTo(780f, 229f, 795f, 214.5f)
                quadTo(810f, 200f, 830f, 200f)
                quadTo(851f, 200f, 865.5f, 214.5f)
                quadTo(880f, 229f, 880f, 250f)
                lineTo(880f, 710f)
                quadTo(880f, 730f, 865.5f, 745f)
                quadTo(851f, 760f, 830f, 760f)
                close()
                moveTo(80f, 630f)
                lineTo(80f, 570f)
                quadTo(118f, 570f, 144f, 543.5f)
                quadTo(170f, 517f, 170f, 480f)
                quadTo(170f, 442f, 144f, 416f)
                quadTo(118f, 390f, 80f, 390f)
                lineTo(80f, 330f)
                quadTo(143f, 330f, 186.5f, 373.5f)
                quadTo(230f, 417f, 230f, 480f)
                quadTo(230f, 542f, 186.5f, 586f)
                quadTo(143f, 630f, 80f, 630f)
                close()
            }
        }.build()
        return _NestSunblock!!
    }

@Suppress("ObjectPropertyName")
private var _NestSunblock: ImageVector? = null
