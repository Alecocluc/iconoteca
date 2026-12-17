package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Padding: ImageVector
    get() {
        if (_Padding != null) {
            return _Padding!!
        }
        _Padding = ImageVector.Builder(
            name = "Padding",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(328f, 323f)
                quadTo(337f, 314f, 337f, 302f)
                quadTo(337f, 290f, 328f, 281f)
                quadTo(319f, 272f, 307f, 272f)
                quadTo(295f, 272f, 286f, 281f)
                quadTo(277f, 290f, 277f, 302f)
                quadTo(277f, 314f, 286f, 323f)
                quadTo(295f, 332f, 307f, 332f)
                quadTo(319f, 332f, 328f, 323f)
                close()
                moveTo(501f, 323f)
                quadTo(510f, 314f, 510f, 302f)
                quadTo(510f, 290f, 501f, 281f)
                quadTo(492f, 272f, 480f, 272f)
                quadTo(468f, 272f, 459f, 281f)
                quadTo(450f, 290f, 450f, 302f)
                quadTo(450f, 314f, 459f, 323f)
                quadTo(468f, 332f, 480f, 332f)
                quadTo(492f, 332f, 501f, 323f)
                close()
                moveTo(674f, 323f)
                quadTo(683f, 314f, 683f, 302f)
                quadTo(683f, 290f, 674f, 281f)
                quadTo(665f, 272f, 653f, 272f)
                quadTo(641f, 272f, 632f, 281f)
                quadTo(623f, 290f, 623f, 302f)
                quadTo(623f, 314f, 632f, 323f)
                quadTo(641f, 332f, 653f, 332f)
                quadTo(665f, 332f, 674f, 323f)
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
        return _Padding!!
    }

@Suppress("ObjectPropertyName")
private var _Padding: ImageVector? = null
