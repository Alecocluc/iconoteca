package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.GoogleHomeDevices: ImageVector
    get() {
        if (_GoogleHomeDevices != null) {
            return _GoogleHomeDevices!!
        }
        _GoogleHomeDevices = ImageVector.Builder(
            name = "GoogleHomeDevices",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(322f, 840f)
                lineTo(322f, 753f)
                lineTo(72f, 753f)
                lineTo(72f, 120f)
                lineTo(872f, 120f)
                lineTo(872f, 305f)
                lineTo(812f, 305f)
                lineTo(812f, 180f)
                lineTo(132f, 180f)
                lineTo(132f, 693f)
                lineTo(480f, 693f)
                lineTo(480f, 840f)
                lineTo(322f, 840f)
                close()
                moveTo(649f, 603f)
                quadTo(676f, 576f, 714f, 576f)
                quadTo(752f, 576f, 779f, 603f)
                quadTo(806f, 630f, 806f, 668f)
                quadTo(806f, 706f, 779f, 733f)
                quadTo(752f, 760f, 714f, 760f)
                quadTo(676f, 760f, 649f, 733f)
                quadTo(622f, 706f, 622f, 668f)
                quadTo(622f, 630f, 649f, 603f)
                close()
                moveTo(888f, 335f)
                lineTo(888f, 840f)
                lineTo(540f, 840f)
                lineTo(540f, 335f)
                lineTo(888f, 335f)
                close()
                moveTo(672f, 392f)
                quadTo(654f, 410f, 654f, 434f)
                quadTo(654f, 458f, 672f, 476f)
                quadTo(690f, 494f, 714f, 494f)
                quadTo(738f, 494f, 756f, 476f)
                quadTo(774f, 458f, 774f, 434f)
                quadTo(774f, 410f, 756f, 392f)
                quadTo(738f, 374f, 714f, 374f)
                quadTo(690f, 374f, 672f, 392f)
                close()
                moveTo(810.5f, 764.5f)
                quadTo(848f, 727f, 848f, 668f)
                quadTo(848f, 609f, 810.5f, 571.5f)
                quadTo(773f, 534f, 714f, 534f)
                quadTo(655f, 534f, 617.5f, 571.5f)
                quadTo(580f, 609f, 580f, 668f)
                quadTo(580f, 727f, 617.5f, 764.5f)
                quadTo(655f, 802f, 714f, 802f)
                quadTo(773f, 802f, 810.5f, 764.5f)
                close()
            }
        }.build()
        return _GoogleHomeDevices!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleHomeDevices: ImageVector? = null
