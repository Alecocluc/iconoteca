package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Html: ImageVector
    get() {
        if (_Html != null) {
            return _Html!!
        }
        _Html = ImageVector.Builder(
            name = "Html",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 600f)
                lineTo(0f, 360f)
                lineTo(48f, 360f)
                lineTo(48f, 449f)
                lineTo(156f, 449f)
                lineTo(156f, 360f)
                lineTo(204f, 360f)
                lineTo(204f, 600f)
                lineTo(156f, 600f)
                lineTo(156f, 497f)
                lineTo(48f, 497f)
                lineTo(48f, 600f)
                lineTo(0f, 600f)
                close()
                moveTo(316f, 600f)
                lineTo(316f, 408f)
                lineTo(246f, 408f)
                lineTo(246f, 360f)
                lineTo(434f, 360f)
                lineTo(434f, 408f)
                lineTo(364f, 408f)
                lineTo(364f, 600f)
                lineTo(316f, 600f)
                close()
                moveTo(476f, 600f)
                lineTo(476f, 394f)
                quadTo(476f, 379f, 485.5f, 369.5f)
                quadTo(495f, 360f, 510f, 360f)
                lineTo(710f, 360f)
                quadTo(725f, 360f, 734.5f, 369.5f)
                quadTo(744f, 379f, 744f, 394f)
                lineTo(744f, 600f)
                lineTo(696f, 600f)
                lineTo(696f, 408f)
                lineTo(634f, 408f)
                lineTo(634f, 558f)
                lineTo(586f, 558f)
                lineTo(586f, 408f)
                lineTo(524f, 408f)
                lineTo(524f, 600f)
                lineTo(476f, 600f)
                close()
                moveTo(802f, 600f)
                lineTo(802f, 360f)
                lineTo(850f, 360f)
                lineTo(850f, 552f)
                lineTo(960f, 552f)
                lineTo(960f, 600f)
                lineTo(802f, 600f)
                close()
            }
        }.build()
        return _Html!!
    }

@Suppress("ObjectPropertyName")
private var _Html: ImageVector? = null
