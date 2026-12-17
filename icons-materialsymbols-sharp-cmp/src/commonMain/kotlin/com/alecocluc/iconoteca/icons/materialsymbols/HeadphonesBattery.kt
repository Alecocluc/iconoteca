package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HeadphonesBattery: ImageVector
    get() {
        if (_HeadphonesBattery != null) {
            return _HeadphonesBattery!!
        }
        _HeadphonesBattery = ImageVector.Builder(
            name = "HeadphonesBattery",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 720f)
                lineTo(80f, 720f)
                lineTo(80f, 480f)
                quadTo(80f, 380f, 150f, 310f)
                quadTo(220f, 240f, 320f, 240f)
                quadTo(420f, 240f, 490f, 310f)
                quadTo(560f, 380f, 560f, 480f)
                lineTo(560f, 720f)
                lineTo(420f, 720f)
                lineTo(420f, 540f)
                lineTo(520f, 540f)
                lineTo(520f, 480f)
                quadTo(520f, 396.67f, 461.74f, 338.33f)
                quadTo(403.47f, 280f, 320.24f, 280f)
                quadTo(237f, 280f, 178.5f, 338.33f)
                quadTo(120f, 396.67f, 120f, 480f)
                lineTo(120f, 540f)
                lineTo(220f, 540f)
                lineTo(220f, 720f)
                close()
                moveTo(659f, 720f)
                lineTo(659f, 273f)
                lineTo(737f, 273f)
                lineTo(737f, 240f)
                lineTo(797f, 240f)
                lineTo(797f, 273f)
                lineTo(880f, 273f)
                lineTo(880f, 720f)
                lineTo(659f, 720f)
                close()
                moveTo(719f, 660f)
                lineTo(820f, 660f)
                lineTo(719f, 660f)
                close()
                moveTo(719f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 333f)
                lineTo(719f, 333f)
                lineTo(719f, 660f)
                close()
            }
        }.build()
        return _HeadphonesBattery!!
    }

@Suppress("ObjectPropertyName")
private var _HeadphonesBattery: ImageVector? = null
