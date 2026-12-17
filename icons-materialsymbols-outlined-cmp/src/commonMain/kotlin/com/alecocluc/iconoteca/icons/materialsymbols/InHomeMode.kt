package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.InHomeMode: ImageVector
    get() {
        if (_InHomeMode != null) {
            return _InHomeMode!!
        }
        _InHomeMode = ImageVector.Builder(
            name = "InHomeMode",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 447f)
                close()
                moveTo(160f, 800f)
                lineTo(160f, 400f)
                lineTo(76f, 464f)
                lineTo(40f, 416f)
                lineTo(480f, 79f)
                lineTo(920f, 416f)
                lineTo(884f, 464f)
                lineTo(480f, 155f)
                lineTo(220f, 354f)
                lineTo(220f, 740f)
                lineTo(412f, 740f)
                lineTo(412f, 800f)
                lineTo(160f, 800f)
                close()
                moveTo(611f, 880f)
                lineTo(456f, 725f)
                lineTo(498f, 682f)
                lineTo(611f, 796f)
                lineTo(838f, 570f)
                lineTo(880f, 612f)
                lineTo(611f, 880f)
                close()
            }
        }.build()
        return _InHomeMode!!
    }

@Suppress("ObjectPropertyName")
private var _InHomeMode: ImageVector? = null
