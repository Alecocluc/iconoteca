package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.OutboxAlt: ImageVector
    get() {
        if (_OutboxAlt != null) {
            return _OutboxAlt!!
        }
        _OutboxAlt = ImageVector.Builder(
            name = "OutboxAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(245f, 699f)
                lineTo(697f, 478f)
                lineTo(245f, 257f)
                lineTo(245f, 699f)
                close()
                moveTo(305f, 609f)
                lineTo(305f, 535f)
                lineTo(437f, 478f)
                lineTo(305f, 421f)
                lineTo(305f, 347f)
                lineTo(588f, 478f)
                lineTo(305f, 609f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _OutboxAlt!!
    }

@Suppress("ObjectPropertyName")
private var _OutboxAlt: ImageVector? = null
