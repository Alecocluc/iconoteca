package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Star: ImageVector
    get() {
        if (_Star != null) {
            return _Star!!
        }
        _Star = ImageVector.Builder(
            name = "Star",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(323f, 715f)
                lineTo(480f, 621f)
                lineTo(637f, 716f)
                lineTo(595f, 538f)
                lineTo(733f, 418f)
                lineTo(551f, 402f)
                lineTo(480f, 234f)
                lineTo(409f, 401f)
                lineTo(227f, 417f)
                lineTo(365f, 537f)
                lineTo(323f, 715f)
                close()
                moveTo(480f, 691f)
                lineTo(294f, 803f)
                quadTo(286f, 808f, 277f, 807.5f)
                quadTo(268f, 807f, 261f, 802f)
                quadTo(254f, 797f, 250.5f, 789f)
                quadTo(247f, 781f, 249f, 771f)
                lineTo(298f, 559f)
                lineTo(134f, 416f)
                quadTo(126f, 409f, 124.5f, 400.5f)
                quadTo(123f, 392f, 125f, 384f)
                quadTo(127f, 376f, 134f, 370.5f)
                quadTo(141f, 365f, 151f, 364f)
                lineTo(368f, 345f)
                lineTo(452f, 145f)
                quadTo(456f, 136f, 464f, 131.5f)
                quadTo(472f, 127f, 480f, 127f)
                quadTo(488f, 127f, 496f, 131.5f)
                quadTo(504f, 136f, 508f, 145f)
                lineTo(592f, 345f)
                lineTo(809f, 364f)
                quadTo(819f, 365f, 826f, 370.5f)
                quadTo(833f, 376f, 835f, 384f)
                quadTo(837f, 392f, 835.5f, 400.5f)
                quadTo(834f, 409f, 826f, 416f)
                lineTo(662f, 559f)
                lineTo(711f, 771f)
                quadTo(713f, 781f, 709.5f, 789f)
                quadTo(706f, 797f, 699f, 802f)
                quadTo(692f, 807f, 683f, 807.5f)
                quadTo(674f, 808f, 666f, 803f)
                lineTo(480f, 691f)
                close()
                moveTo(480f, 485f)
                close()
            }
        }.build()
        return _Star!!
    }

@Suppress("ObjectPropertyName")
private var _Star: ImageVector? = null
