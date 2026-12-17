package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Timer10: ImageVector
    get() {
        if (_Timer10 != null) {
            return _Timer10!!
        }
        _Timer10 = ImageVector.Builder(
            name = "Timer10",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(535f, 680f)
                lineTo(720f, 680f)
                lineTo(720f, 280f)
                lineTo(535f, 280f)
                lineTo(535f, 680f)
                close()
                moveTo(535f, 760f)
                quadTo(501.67f, 760f, 478.33f, 736.67f)
                quadTo(455f, 713.33f, 455f, 680f)
                lineTo(455f, 280f)
                quadTo(455f, 246.67f, 478.33f, 223.33f)
                quadTo(501.67f, 200f, 535f, 200f)
                lineTo(720f, 200f)
                quadTo(753.33f, 200f, 776.67f, 223.33f)
                quadTo(800f, 246.67f, 800f, 280f)
                lineTo(800f, 680f)
                quadTo(800f, 713.33f, 776.67f, 736.67f)
                quadTo(753.33f, 760f, 720f, 760f)
                lineTo(535f, 760f)
                close()
                moveTo(255f, 280f)
                lineTo(201f, 280f)
                quadTo(184.33f, 280f, 172.67f, 268.26f)
                quadTo(161f, 256.53f, 161f, 239.76f)
                quadTo(161f, 223f, 172.67f, 211.5f)
                quadTo(184.33f, 200f, 201f, 200f)
                lineTo(305f, 200f)
                quadTo(317.75f, 200f, 326.38f, 208.62f)
                quadTo(335f, 217.25f, 335f, 230f)
                lineTo(335f, 720f)
                quadTo(335f, 736.67f, 323.26f, 748.33f)
                quadTo(311.53f, 760f, 294.76f, 760f)
                quadTo(278f, 760f, 266.5f, 748.33f)
                quadTo(255f, 736.67f, 255f, 720f)
                lineTo(255f, 280f)
                close()
            }
        }.build()
        return _Timer10!!
    }

@Suppress("ObjectPropertyName")
private var _Timer10: ImageVector? = null
