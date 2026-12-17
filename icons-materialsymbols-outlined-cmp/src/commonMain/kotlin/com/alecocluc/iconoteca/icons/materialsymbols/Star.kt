package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Star: ImageVector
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
                moveTo(233f, 840f)
                lineTo(298f, 559f)
                lineTo(80f, 370f)
                lineTo(368f, 345f)
                lineTo(480f, 80f)
                lineTo(592f, 345f)
                lineTo(880f, 370f)
                lineTo(662f, 559f)
                lineTo(727f, 840f)
                lineTo(480f, 691f)
                lineTo(233f, 840f)
                close()
                moveTo(480f, 485f)
                close()
            }
        }.build()
        return _Star!!
    }

@Suppress("ObjectPropertyName")
private var _Star: ImageVector? = null
