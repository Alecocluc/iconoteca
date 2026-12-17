package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Trip: ImageVector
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
                moveTo(140f, 840f)
                quadTo(115.25f, 840f, 97.63f, 822.37f)
                quadTo(80f, 804.75f, 80f, 780f)
                lineTo(80f, 300f)
                quadTo(80f, 275.25f, 97.63f, 257.62f)
                quadTo(115.25f, 240f, 140f, 240f)
                lineTo(320f, 240f)
                lineTo(320f, 140f)
                quadTo(320f, 115.25f, 337.63f, 97.62f)
                quadTo(355.25f, 80f, 380f, 80f)
                lineTo(580f, 80f)
                quadTo(604.75f, 80f, 622.38f, 97.62f)
                quadTo(640f, 115.25f, 640f, 140f)
                lineTo(640f, 240f)
                lineTo(820f, 240f)
                quadTo(844.75f, 240f, 862.38f, 257.62f)
                quadTo(880f, 275.25f, 880f, 300f)
                lineTo(880f, 780f)
                quadTo(880f, 804.75f, 862.38f, 822.37f)
                quadTo(844.75f, 840f, 820f, 840f)
                lineTo(140f, 840f)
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
