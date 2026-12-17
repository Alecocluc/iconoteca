package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ViewTimeline: ImageVector
    get() {
        if (_ViewTimeline != null) {
            return _ViewTimeline!!
        }
        _ViewTimeline = ImageVector.Builder(
            name = "ViewTimeline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 681f)
                lineTo(440f, 681f)
                quadTo(452.75f, 681f, 461.38f, 672.32f)
                quadTo(470f, 663.65f, 470f, 650.82f)
                quadTo(470f, 638f, 461.38f, 629.5f)
                quadTo(452.75f, 621f, 440f, 621f)
                lineTo(280f, 621f)
                quadTo(267.25f, 621f, 258.63f, 629.68f)
                quadTo(250f, 638.35f, 250f, 651.18f)
                quadTo(250f, 664f, 258.63f, 672.5f)
                quadTo(267.25f, 681f, 280f, 681f)
                close()
                moveTo(400f, 510f)
                lineTo(560f, 510f)
                quadTo(572.75f, 510f, 581.38f, 501.32f)
                quadTo(590f, 492.65f, 590f, 479.82f)
                quadTo(590f, 467f, 581.38f, 458.5f)
                quadTo(572.75f, 450f, 560f, 450f)
                lineTo(400f, 450f)
                quadTo(387.25f, 450f, 378.63f, 458.68f)
                quadTo(370f, 467.35f, 370f, 480.18f)
                quadTo(370f, 493f, 378.63f, 501.5f)
                quadTo(387.25f, 510f, 400f, 510f)
                close()
                moveTo(520f, 339f)
                lineTo(680f, 339f)
                quadTo(692.75f, 339f, 701.38f, 330.32f)
                quadTo(710f, 321.65f, 710f, 308.82f)
                quadTo(710f, 296f, 701.38f, 287.5f)
                quadTo(692.75f, 279f, 680f, 279f)
                lineTo(520f, 279f)
                quadTo(507.25f, 279f, 498.63f, 287.68f)
                quadTo(490f, 296.35f, 490f, 309.18f)
                quadTo(490f, 322f, 498.63f, 330.5f)
                quadTo(507.25f, 339f, 520f, 339f)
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
        return _ViewTimeline!!
    }

@Suppress("ObjectPropertyName")
private var _ViewTimeline: ImageVector? = null
