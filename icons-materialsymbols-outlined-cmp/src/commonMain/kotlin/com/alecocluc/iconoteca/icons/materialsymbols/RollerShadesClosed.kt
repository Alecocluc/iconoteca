package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RollerShadesClosed: ImageVector
    get() {
        if (_RollerShadesClosed != null) {
            return _RollerShadesClosed!!
        }
        _RollerShadesClosed = ImageVector.Builder(
            name = "RollerShadesClosed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 840f)
                lineTo(80f, 780f)
                lineTo(160f, 780f)
                lineTo(160f, 120f)
                lineTo(800f, 120f)
                lineTo(800f, 780f)
                lineTo(880f, 780f)
                lineTo(880f, 840f)
                lineTo(540f, 840f)
                quadTo(540f, 864.86f, 522.4f, 882.43f)
                quadTo(504.8f, 900f, 479.9f, 900f)
                quadTo(455f, 900f, 437.5f, 882.43f)
                quadTo(420f, 864.86f, 420f, 840f)
                lineTo(80f, 840f)
                close()
                moveTo(220f, 610f)
                lineTo(740f, 610f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                lineTo(220f, 610f)
                close()
                moveTo(220f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 670f)
                lineTo(220f, 670f)
                lineTo(220f, 780f)
                close()
                moveTo(510f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 670f)
                lineTo(510f, 670f)
                lineTo(510f, 780f)
                close()
                moveTo(220f, 180f)
                lineTo(740f, 180f)
                lineTo(220f, 180f)
                close()
            }
        }.build()
        return _RollerShadesClosed!!
    }

@Suppress("ObjectPropertyName")
private var _RollerShadesClosed: ImageVector? = null
