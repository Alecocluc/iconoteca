package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FiberNew: ImageVector
    get() {
        if (_FiberNew != null) {
            return _FiberNew!!
        }
        _FiberNew = ImageVector.Builder(
            name = "FiberNew",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(40f, 160f)
                lineTo(920f, 160f)
                lineTo(920f, 800f)
                lineTo(40f, 800f)
                close()
                moveTo(100f, 740f)
                lineTo(860f, 740f)
                lineTo(860f, 220f)
                lineTo(100f, 220f)
                lineTo(100f, 740f)
                close()
                moveTo(130f, 603f)
                lineTo(175f, 603f)
                lineTo(175f, 433f)
                lineTo(291f, 603f)
                lineTo(334f, 603f)
                lineTo(334f, 357f)
                lineTo(289f, 357f)
                lineTo(289f, 527f)
                lineTo(175f, 357f)
                lineTo(130f, 357f)
                lineTo(130f, 603f)
                close()
                moveTo(379f, 603f)
                lineTo(536f, 603f)
                lineTo(536f, 558f)
                lineTo(429f, 558f)
                lineTo(429f, 504f)
                lineTo(536f, 504f)
                lineTo(536f, 459f)
                lineTo(429f, 459f)
                lineTo(429f, 403f)
                lineTo(536f, 403f)
                lineTo(536f, 357f)
                lineTo(379f, 357f)
                lineTo(379f, 603f)
                close()
                moveTo(594f, 603f)
                lineTo(831f, 603f)
                lineTo(831f, 357f)
                lineTo(786f, 357f)
                lineTo(786f, 553f)
                lineTo(733f, 553f)
                lineTo(733f, 398f)
                lineTo(688f, 398f)
                lineTo(688f, 553f)
                lineTo(639f, 553f)
                lineTo(639f, 357f)
                lineTo(594f, 357f)
                lineTo(594f, 603f)
                close()
                moveTo(100f, 740f)
                lineTo(100f, 220f)
                lineTo(100f, 740f)
                close()
            }
        }.build()
        return _FiberNew!!
    }

@Suppress("ObjectPropertyName")
private var _FiberNew: ImageVector? = null
