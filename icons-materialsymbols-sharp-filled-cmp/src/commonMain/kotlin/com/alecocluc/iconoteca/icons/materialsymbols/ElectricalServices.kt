package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ElectricalServices: ImageVector
    get() {
        if (_ElectricalServices != null) {
            return _ElectricalServices!!
        }
        _ElectricalServices = ImageVector.Builder(
            name = "ElectricalServices",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(715f, 600f)
                lineTo(715f, 540f)
                lineTo(840f, 540f)
                lineTo(840f, 600f)
                lineTo(715f, 600f)
                close()
                moveTo(715f, 760f)
                lineTo(715f, 700f)
                lineTo(840f, 700f)
                lineTo(840f, 760f)
                lineTo(715f, 760f)
                close()
                moveTo(490f, 800f)
                lineTo(490f, 720f)
                lineTo(395f, 720f)
                lineTo(395f, 580f)
                lineTo(490f, 580f)
                lineTo(490f, 500f)
                lineTo(685f, 500f)
                lineTo(685f, 800f)
                lineTo(490f, 800f)
                close()
                moveTo(120f, 680f)
                lineTo(120f, 370f)
                lineTo(415f, 370f)
                lineTo(415f, 220f)
                lineTo(160f, 220f)
                lineTo(160f, 160f)
                lineTo(475f, 160f)
                lineTo(475f, 430f)
                lineTo(180f, 430f)
                lineTo(180f, 620f)
                lineTo(365f, 620f)
                lineTo(365f, 680f)
                lineTo(120f, 680f)
                close()
            }
        }.build()
        return _ElectricalServices!!
    }

@Suppress("ObjectPropertyName")
private var _ElectricalServices: ImageVector? = null
