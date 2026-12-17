package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Diamond: ImageVector
    get() {
        if (_Diamond != null) {
            return _Diamond!!
        }
        _Diamond = ImageVector.Builder(
            name = "Diamond",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(358f, 335f)
                lineTo(602f, 335f)
                lineTo(497f, 120f)
                lineTo(463f, 120f)
                lineTo(358f, 335f)
                close()
                moveTo(455f, 810f)
                lineTo(455f, 385f)
                lineTo(101f, 385f)
                lineTo(455f, 810f)
                close()
                moveTo(505f, 810f)
                lineTo(859f, 385f)
                lineTo(505f, 385f)
                lineTo(505f, 810f)
                close()
                moveTo(658f, 335f)
                lineTo(867f, 335f)
                lineTo(777f, 153f)
                quadTo(769f, 138f, 754.5f, 129f)
                quadTo(740f, 120f, 723f, 120f)
                lineTo(553f, 120f)
                lineTo(658f, 335f)
                close()
                moveTo(93f, 335f)
                lineTo(302f, 335f)
                lineTo(407f, 120f)
                lineTo(237f, 120f)
                quadTo(220f, 120f, 205.5f, 129f)
                quadTo(191f, 138f, 183f, 153f)
                lineTo(93f, 335f)
                close()
            }
        }.build()
        return _Diamond!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond: ImageVector? = null
