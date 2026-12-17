package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.OutgoingMail: ImageVector
    get() {
        if (_OutgoingMail != null) {
            return _OutgoingMail!!
        }
        _OutgoingMail = ImageVector.Builder(
            name = "OutgoingMail",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(734f, 796f)
                lineTo(692f, 754f)
                lineTo(765f, 680f)
                lineTo(584f, 680f)
                lineTo(584f, 620f)
                lineTo(765f, 620f)
                lineTo(692f, 546f)
                lineTo(734f, 504f)
                lineTo(880f, 650f)
                lineTo(734f, 796f)
                close()
                moveTo(416f, 428f)
                lineTo(700f, 249f)
                lineTo(700f, 180f)
                lineTo(416f, 354f)
                lineTo(140f, 180f)
                lineTo(140f, 254f)
                lineTo(416f, 428f)
                close()
                moveTo(140f, 680f)
                quadTo(115.2f, 680f, 97.6f, 662.4f)
                quadTo(80f, 644.8f, 80f, 620f)
                lineTo(80f, 180f)
                quadTo(80f, 155.2f, 97.6f, 137.6f)
                quadTo(115.2f, 120f, 140f, 120f)
                lineTo(700f, 120f)
                quadTo(724.8f, 120f, 742.4f, 137.6f)
                quadTo(760f, 155.2f, 760f, 180f)
                lineTo(760f, 412f)
                quadTo(752.5f, 411f, 745f, 410.5f)
                quadTo(737.5f, 410f, 730f, 410f)
                quadTo(627f, 410f, 558.5f, 477f)
                quadTo(490f, 544f, 490f, 647f)
                quadTo(490f, 655.33f, 490.5f, 663.67f)
                quadTo(491f, 672f, 493f, 680f)
                lineTo(140f, 680f)
                close()
            }
        }.build()
        return _OutgoingMail!!
    }

@Suppress("ObjectPropertyName")
private var _OutgoingMail: ImageVector? = null
