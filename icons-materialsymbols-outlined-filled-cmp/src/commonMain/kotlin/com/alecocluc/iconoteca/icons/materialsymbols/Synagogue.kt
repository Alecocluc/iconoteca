package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Synagogue: ImageVector
    get() {
        if (_Synagogue != null) {
            return _Synagogue!!
        }
        _Synagogue = ImageVector.Builder(
            name = "Synagogue",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(750f, 330f)
                lineTo(750f, 280f)
                quadTo(750f, 244f, 774.5f, 219.5f)
                quadTo(799f, 195f, 835f, 195f)
                quadTo(871f, 195f, 895.5f, 219.5f)
                quadTo(920f, 244f, 920f, 280f)
                lineTo(920f, 330f)
                lineTo(750f, 330f)
                close()
                moveTo(40f, 330f)
                lineTo(40f, 280f)
                quadTo(40f, 244f, 64.5f, 219.5f)
                quadTo(89f, 195f, 125f, 195f)
                quadTo(161f, 195f, 185.5f, 219.5f)
                quadTo(210f, 244f, 210f, 280f)
                lineTo(210f, 330f)
                lineTo(40f, 330f)
                close()
                moveTo(40f, 840f)
                lineTo(40f, 360f)
                lineTo(210f, 360f)
                lineTo(210f, 840f)
                lineTo(40f, 840f)
                close()
                moveTo(240f, 840f)
                lineTo(240f, 320f)
                lineTo(480f, 120f)
                lineTo(720f, 320f)
                lineTo(720f, 840f)
                lineTo(560f, 840f)
                lineTo(560f, 640f)
                quadTo(560f, 605f, 537.5f, 582.5f)
                quadTo(515f, 560f, 480f, 560f)
                quadTo(445f, 560f, 422.5f, 582.5f)
                quadTo(400f, 605f, 400f, 640f)
                lineTo(400f, 840f)
                lineTo(240f, 840f)
                close()
                moveTo(750f, 840f)
                lineTo(750f, 360f)
                lineTo(920f, 360f)
                lineTo(920f, 840f)
                lineTo(750f, 840f)
                close()
                moveTo(519f, 439f)
                quadTo(535f, 423f, 535f, 400f)
                quadTo(535f, 377f, 519f, 361f)
                quadTo(503f, 345f, 480f, 345f)
                quadTo(457f, 345f, 441f, 361f)
                quadTo(425f, 377f, 425f, 400f)
                quadTo(425f, 423f, 441f, 439f)
                quadTo(457f, 455f, 480f, 455f)
                quadTo(503f, 455f, 519f, 439f)
                close()
            }
        }.build()
        return _Synagogue!!
    }

@Suppress("ObjectPropertyName")
private var _Synagogue: ImageVector? = null
