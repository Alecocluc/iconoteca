package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Workspaces: ImageVector
    get() {
        if (_Workspaces != null) {
            return _Workspaces!!
        }
        _Workspaces = ImageVector.Builder(
            name = "Workspaces",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(123.5f, 796.5f)
                quadTo(80f, 753f, 80f, 690f)
                quadTo(80f, 627f, 123.5f, 583.5f)
                quadTo(167f, 540f, 230f, 540f)
                quadTo(293f, 540f, 336.5f, 583.5f)
                quadTo(380f, 627f, 380f, 690f)
                quadTo(380f, 753f, 336.5f, 796.5f)
                quadTo(293f, 840f, 230f, 840f)
                quadTo(167f, 840f, 123.5f, 796.5f)
                close()
                moveTo(624.5f, 796.5f)
                quadTo(581f, 753f, 581f, 690f)
                quadTo(581f, 627f, 624.5f, 583.5f)
                quadTo(668f, 540f, 731f, 540f)
                quadTo(794f, 540f, 837.5f, 583.5f)
                quadTo(881f, 627f, 881f, 690f)
                quadTo(881f, 753f, 837.5f, 796.5f)
                quadTo(794f, 840f, 731f, 840f)
                quadTo(668f, 840f, 624.5f, 796.5f)
                close()
                moveTo(374.5f, 375.5f)
                quadTo(331f, 332f, 331f, 269f)
                quadTo(331f, 206f, 374.5f, 162.5f)
                quadTo(418f, 119f, 481f, 119f)
                quadTo(544f, 119f, 587.5f, 162.5f)
                quadTo(631f, 206f, 631f, 269f)
                quadTo(631f, 332f, 587.5f, 375.5f)
                quadTo(544f, 419f, 481f, 419f)
                quadTo(418f, 419f, 374.5f, 375.5f)
                close()
            }
        }.build()
        return _Workspaces!!
    }

@Suppress("ObjectPropertyName")
private var _Workspaces: ImageVector? = null
