package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StarShine: ImageVector
    get() {
        if (_StarShine != null) {
            return _StarShine!!
        }
        _StarShine = ImageVector.Builder(
            name = "StarShine",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(852f, 734f)
                lineTo(746f, 628f)
                lineTo(788f, 586f)
                lineTo(894f, 692f)
                lineTo(852f, 734f)
                close()
                moveTo(708f, 254f)
                lineTo(666f, 212f)
                lineTo(772f, 106f)
                lineTo(814f, 148f)
                lineTo(708f, 254f)
                close()
                moveTo(252f, 254f)
                lineTo(146f, 148f)
                lineTo(188f, 106f)
                lineTo(294f, 212f)
                lineTo(252f, 254f)
                close()
                moveTo(108f, 734f)
                lineTo(66f, 692f)
                lineTo(172f, 586f)
                lineTo(214f, 628f)
                lineTo(108f, 734f)
                close()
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
                moveTo(480f, 475f)
                close()
            }
        }.build()
        return _StarShine!!
    }

@Suppress("ObjectPropertyName")
private var _StarShine: ImageVector? = null
