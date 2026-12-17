package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Airlines: ImageVector
    get() {
        if (_Airlines != null) {
            return _Airlines!!
        }
        _Airlines = ImageVector.Builder(
            name = "Airlines",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(194f, 740f)
                lineTo(711f, 740f)
                lineTo(808f, 220f)
                lineTo(551f, 220f)
                lineTo(194f, 740f)
                close()
                moveTo(80f, 800f)
                lineTo(520f, 160f)
                lineTo(880f, 160f)
                lineTo(760f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(579.58f, 540f)
                quadTo(613f, 540f, 636.5f, 516.92f)
                quadTo(660f, 493.85f, 660f, 460.42f)
                quadTo(660f, 427f, 636.72f, 403.5f)
                quadTo(613.44f, 380f, 579.72f, 380f)
                quadTo(546f, 380f, 523f, 403.28f)
                quadTo(500f, 426.56f, 500f, 460.28f)
                quadTo(500f, 494f, 523.08f, 517f)
                quadTo(546.15f, 540f, 579.58f, 540f)
                close()
                moveTo(194f, 740f)
                lineTo(711f, 740f)
                lineTo(194f, 740f)
                close()
            }
        }.build()
        return _Airlines!!
    }

@Suppress("ObjectPropertyName")
private var _Airlines: ImageVector? = null
