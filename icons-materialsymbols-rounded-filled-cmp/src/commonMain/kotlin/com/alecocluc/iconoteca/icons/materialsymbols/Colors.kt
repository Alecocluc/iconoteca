package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Colors: ImageVector
    get() {
        if (_Colors != null) {
            return _Colors!!
        }
        _Colors = ImageVector.Builder(
            name = "Colors",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(348f, 822f)
                lineTo(98f, 572f)
                quadTo(89f, 562.88f, 84.5f, 551.94f)
                quadTo(80f, 541f, 80f, 529.3f)
                quadTo(80f, 517.6f, 84.5f, 506.8f)
                quadTo(89f, 496f, 98f, 487f)
                lineTo(348f, 237f)
                lineTo(255f, 144f)
                quadTo(246f, 135f, 246f, 123f)
                quadTo(246f, 111f, 255f, 102f)
                quadTo(264f, 93f, 276.42f, 93f)
                quadTo(288.85f, 93f, 298f, 102f)
                lineTo(683f, 487f)
                quadTo(692.47f, 496f, 696.74f, 506.8f)
                quadTo(701f, 517.6f, 701f, 529.3f)
                quadTo(701f, 541f, 696.74f, 551.94f)
                quadTo(692.47f, 562.88f, 683f, 572f)
                lineTo(433f, 822f)
                quadTo(424f, 831f, 413.2f, 835.5f)
                quadTo(402.4f, 840f, 390.7f, 840f)
                quadTo(379f, 840f, 368.06f, 835.5f)
                quadTo(357.12f, 831f, 348f, 822f)
                close()
                moveTo(391f, 280f)
                lineTo(141f, 530f)
                lineTo(641f, 530f)
                lineTo(391f, 280f)
                close()
                moveTo(799.66f, 840f)
                quadTo(766.31f, 840f, 743.16f, 816.82f)
                quadTo(720f, 793.64f, 720f, 760f)
                quadTo(720f, 733.72f, 730f, 710.36f)
                quadTo(740f, 687f, 756f, 667f)
                lineTo(782f, 633f)
                quadTo(789f, 624f, 800f, 624f)
                quadTo(811f, 624f, 818f, 633f)
                lineTo(844f, 667f)
                quadTo(859f, 687f, 869.5f, 710.36f)
                quadTo(880f, 733.72f, 880f, 760f)
                quadTo(880f, 793.64f, 856.5f, 816.82f)
                quadTo(833f, 840f, 799.66f, 840f)
                close()
            }
        }.build()
        return _Colors!!
    }

@Suppress("ObjectPropertyName")
private var _Colors: ImageVector? = null
