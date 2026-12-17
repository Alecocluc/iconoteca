package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SettopComponent: ImageVector
    get() {
        if (_SettopComponent != null) {
            return _SettopComponent!!
        }
        _SettopComponent = ImageVector.Builder(
            name = "SettopComponent",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 680f)
                lineTo(80f, 280f)
                lineTo(880f, 280f)
                lineTo(880f, 680f)
                lineTo(80f, 680f)
                close()
                moveTo(140f, 620f)
                lineTo(820f, 620f)
                lineTo(820f, 340f)
                lineTo(140f, 340f)
                lineTo(140f, 620f)
                close()
                moveTo(220f, 510f)
                lineTo(440f, 510f)
                lineTo(440f, 450f)
                lineTo(220f, 450f)
                lineTo(220f, 510f)
                close()
                moveTo(611.5f, 501.32f)
                quadTo(620f, 492.65f, 620f, 479.82f)
                quadTo(620f, 467f, 611.32f, 458.5f)
                quadTo(602.65f, 450f, 589.82f, 450f)
                quadTo(577f, 450f, 568.5f, 458.68f)
                quadTo(560f, 467.35f, 560f, 480.18f)
                quadTo(560f, 493f, 568.68f, 501.5f)
                quadTo(577.35f, 510f, 590.18f, 510f)
                quadTo(603f, 510f, 611.5f, 501.32f)
                close()
                moveTo(731.5f, 501.32f)
                quadTo(740f, 492.65f, 740f, 479.82f)
                quadTo(740f, 467f, 731.32f, 458.5f)
                quadTo(722.65f, 450f, 709.82f, 450f)
                quadTo(697f, 450f, 688.5f, 458.68f)
                quadTo(680f, 467.35f, 680f, 480.18f)
                quadTo(680f, 493f, 688.68f, 501.5f)
                quadTo(697.35f, 510f, 710.18f, 510f)
                quadTo(723f, 510f, 731.5f, 501.32f)
                close()
                moveTo(140f, 620f)
                lineTo(140f, 340f)
                lineTo(140f, 620f)
                close()
            }
        }.build()
        return _SettopComponent!!
    }

@Suppress("ObjectPropertyName")
private var _SettopComponent: ImageVector? = null
