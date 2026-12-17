package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Trip: ImageVector
    get() {
        if (_Trip != null) {
            return _Trip!!
        }
        _Trip = ImageVector.Builder(
            name = "Trip",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 80f)
                lineTo(640f, 80f)
                lineTo(640f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(380f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(380f, 140f)
                lineTo(380f, 240f)
                close()
                moveTo(247f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 780f)
                lineTo(247f, 780f)
                lineTo(247f, 300f)
                close()
                moveTo(654f, 780f)
                lineTo(654f, 300f)
                lineTo(307f, 300f)
                lineTo(307f, 780f)
                lineTo(654f, 780f)
                close()
                moveTo(714f, 300f)
                lineTo(714f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 300f)
                lineTo(714f, 300f)
                close()
                moveTo(480f, 535f)
                close()
            }
        }.build()
        return _Trip!!
    }

@Suppress("ObjectPropertyName")
private var _Trip: ImageVector? = null
