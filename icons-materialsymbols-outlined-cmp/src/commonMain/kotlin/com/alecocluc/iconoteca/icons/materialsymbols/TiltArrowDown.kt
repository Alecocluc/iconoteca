package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TiltArrowDown: ImageVector
    get() {
        if (_TiltArrowDown != null) {
            return _TiltArrowDown!!
        }
        _TiltArrowDown = ImageVector.Builder(
            name = "TiltArrowDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 840f)
                quadTo(196f, 840f, 178f, 822f)
                quadTo(160f, 804f, 160f, 780f)
                lineTo(160f, 180f)
                quadTo(160f, 156f, 178f, 138f)
                quadTo(196f, 120f, 220f, 120f)
                lineTo(740f, 120f)
                quadTo(764f, 120f, 782f, 138f)
                quadTo(800f, 156f, 800f, 180f)
                lineTo(800f, 780f)
                quadTo(800f, 804f, 782f, 822f)
                quadTo(764f, 840f, 740f, 840f)
                lineTo(220f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 780f)
                close()
                moveTo(450f, 547f)
                lineTo(376f, 473f)
                lineTo(334f, 515f)
                lineTo(480f, 661f)
                lineTo(626f, 515f)
                lineTo(584f, 473f)
                lineTo(510f, 547f)
                lineTo(510f, 320f)
                lineTo(450f, 320f)
                lineTo(450f, 547f)
                close()
                moveTo(740f, 780f)
                lineTo(220f, 780f)
                lineTo(740f, 780f)
                close()
            }
        }.build()
        return _TiltArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _TiltArrowDown: ImageVector? = null
