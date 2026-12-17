package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Dangerous: ImageVector
    get() {
        if (_Dangerous != null) {
            return _Dangerous!!
        }
        _Dangerous = ImageVector.Builder(
            name = "Dangerous",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 840f)
                lineTo(120f, 630f)
                lineTo(120f, 330f)
                lineTo(330f, 120f)
                lineTo(630f, 120f)
                lineTo(840f, 330f)
                lineTo(840f, 630f)
                lineTo(630f, 840f)
                lineTo(330f, 840f)
                close()
                moveTo(357f, 645f)
                lineTo(480f, 522f)
                lineTo(603f, 645f)
                lineTo(645f, 603f)
                lineTo(522f, 480f)
                lineTo(645f, 357f)
                lineTo(603f, 315f)
                lineTo(480f, 438f)
                lineTo(357f, 315f)
                lineTo(315f, 357f)
                lineTo(438f, 480f)
                lineTo(315f, 603f)
                lineTo(357f, 645f)
                close()
                moveTo(355f, 780f)
                lineTo(605f, 780f)
                lineTo(780f, 605f)
                lineTo(780f, 355f)
                lineTo(605f, 180f)
                lineTo(355f, 180f)
                lineTo(180f, 355f)
                lineTo(180f, 605f)
                lineTo(355f, 780f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Dangerous!!
    }

@Suppress("ObjectPropertyName")
private var _Dangerous: ImageVector? = null
