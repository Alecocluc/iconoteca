package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Traffic: ImageVector
    get() {
        if (_Traffic != null) {
            return _Traffic!!
        }
        _Traffic = ImageVector.Builder(
            name = "Traffic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(521f, 709f)
                quadTo(538f, 692f, 538f, 668f)
                quadTo(538f, 644f, 521f, 627f)
                quadTo(504f, 610f, 480f, 610f)
                quadTo(456f, 610f, 439f, 627f)
                quadTo(422f, 644f, 422f, 668f)
                quadTo(422f, 692f, 439f, 709f)
                quadTo(456f, 726f, 480f, 726f)
                quadTo(504f, 726f, 521f, 709f)
                close()
                moveTo(521f, 521f)
                quadTo(538f, 504f, 538f, 480f)
                quadTo(538f, 456f, 521f, 439f)
                quadTo(504f, 422f, 480f, 422f)
                quadTo(456f, 422f, 439f, 439f)
                quadTo(422f, 456f, 422f, 480f)
                quadTo(422f, 504f, 439f, 521f)
                quadTo(456f, 538f, 480f, 538f)
                quadTo(504f, 538f, 521f, 521f)
                close()
                moveTo(521f, 333f)
                quadTo(538f, 316f, 538f, 292f)
                quadTo(538f, 268f, 521f, 251f)
                quadTo(504f, 234f, 480f, 234f)
                quadTo(456f, 234f, 439f, 251f)
                quadTo(422f, 268f, 422f, 292f)
                quadTo(422f, 316f, 439f, 333f)
                quadTo(456f, 350f, 480f, 350f)
                quadTo(504f, 350f, 521f, 333f)
                close()
                moveTo(275f, 840f)
                lineTo(275f, 739f)
                quadTo(224f, 728f, 192f, 693f)
                quadTo(160f, 658f, 160f, 613f)
                lineTo(275f, 613f)
                lineTo(275f, 533f)
                quadTo(224f, 522f, 192f, 485.5f)
                quadTo(160f, 449f, 160f, 406f)
                lineTo(275f, 406f)
                lineTo(275f, 329f)
                quadTo(224f, 318f, 192f, 282f)
                quadTo(160f, 246f, 160f, 203f)
                lineTo(275f, 203f)
                lineTo(275f, 120f)
                lineTo(685f, 120f)
                lineTo(685f, 203f)
                lineTo(800f, 203f)
                quadTo(800f, 246f, 768f, 282f)
                quadTo(736f, 318f, 685f, 329f)
                lineTo(685f, 406f)
                lineTo(800f, 406f)
                quadTo(800f, 449f, 768f, 485.5f)
                quadTo(736f, 522f, 685f, 533f)
                lineTo(685f, 613f)
                lineTo(800f, 613f)
                quadTo(800f, 658f, 768f, 693f)
                quadTo(736f, 728f, 685f, 739f)
                lineTo(685f, 840f)
                lineTo(275f, 840f)
                close()
                moveTo(335f, 780f)
                lineTo(625f, 780f)
                lineTo(625f, 180f)
                lineTo(335f, 180f)
                lineTo(335f, 780f)
                close()
                moveTo(335f, 780f)
                lineTo(335f, 180f)
                lineTo(335f, 780f)
                close()
            }
        }.build()
        return _Traffic!!
    }

@Suppress("ObjectPropertyName")
private var _Traffic: ImageVector? = null
