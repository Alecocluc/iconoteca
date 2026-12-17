package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Outlet: ImageVector
    get() {
        if (_Outlet != null) {
            return _Outlet!!
        }
        _Outlet = ImageVector.Builder(
            name = "Outlet",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 470f)
                lineTo(390f, 470f)
                lineTo(390f, 290f)
                lineTo(330f, 290f)
                lineTo(330f, 470f)
                close()
                moveTo(410f, 710f)
                lineTo(550f, 710f)
                lineTo(550f, 570f)
                lineTo(410f, 570f)
                lineTo(410f, 710f)
                close()
                moveTo(570f, 470f)
                lineTo(630f, 470f)
                lineTo(630f, 290f)
                lineTo(570f, 290f)
                lineTo(570f, 470f)
                close()
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
            }
        }.build()
        return _Outlet!!
    }

@Suppress("ObjectPropertyName")
private var _Outlet: ImageVector? = null
