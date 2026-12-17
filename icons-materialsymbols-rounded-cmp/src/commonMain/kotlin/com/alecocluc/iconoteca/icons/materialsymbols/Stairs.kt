package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Stairs: ImageVector
    get() {
        if (_Stairs != null) {
            return _Stairs!!
        }
        _Stairs = ImageVector.Builder(
            name = "Stairs",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(407f, 577f)
                lineTo(480f, 577f)
                quadTo(492.75f, 577f, 501.38f, 568.37f)
                quadTo(510f, 559.75f, 510f, 547f)
                lineTo(510f, 444f)
                lineTo(583f, 444f)
                quadTo(595.75f, 444f, 604.38f, 435.37f)
                quadTo(613f, 426.75f, 613f, 414f)
                lineTo(613f, 310f)
                lineTo(680f, 310f)
                quadTo(692.75f, 310f, 701.38f, 301.32f)
                quadTo(710f, 292.65f, 710f, 279.82f)
                quadTo(710f, 267f, 701.38f, 258.5f)
                quadTo(692.75f, 250f, 680f, 250f)
                lineTo(583f, 250f)
                quadTo(570.25f, 250f, 561.63f, 258.62f)
                quadTo(553f, 267.25f, 553f, 280f)
                lineTo(553f, 383f)
                lineTo(480f, 383f)
                quadTo(467.25f, 383f, 458.63f, 391.62f)
                quadTo(450f, 400.25f, 450f, 413f)
                lineTo(450f, 516f)
                lineTo(377f, 516f)
                quadTo(364.25f, 516f, 355.63f, 524.62f)
                quadTo(347f, 533.25f, 347f, 546f)
                lineTo(347f, 650f)
                lineTo(280f, 650f)
                quadTo(267.25f, 650f, 258.63f, 658.68f)
                quadTo(250f, 667.35f, 250f, 680.18f)
                quadTo(250f, 693f, 258.63f, 701.5f)
                quadTo(267.25f, 710f, 280f, 710f)
                lineTo(377f, 710f)
                quadTo(389.75f, 710f, 398.38f, 701.37f)
                quadTo(407f, 692.75f, 407f, 680f)
                lineTo(407f, 577f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _Stairs!!
    }

@Suppress("ObjectPropertyName")
private var _Stairs: ImageVector? = null
