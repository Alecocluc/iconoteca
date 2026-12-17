package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FiberPin: ImageVector
    get() {
        if (_FiberPin != null) {
            return _FiberPin!!
        }
        _FiberPin = ImageVector.Builder(
            name = "FiberPin",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(193f, 603f)
                lineTo(243f, 603f)
                lineTo(243f, 514f)
                lineTo(393f, 514f)
                lineTo(393f, 357f)
                lineTo(193f, 357f)
                lineTo(193f, 603f)
                close()
                moveTo(445f, 603f)
                lineTo(495f, 603f)
                lineTo(495f, 357f)
                lineTo(445f, 357f)
                lineTo(445f, 603f)
                close()
                moveTo(553f, 603f)
                lineTo(598f, 603f)
                lineTo(598f, 425f)
                lineTo(717f, 603f)
                lineTo(766f, 603f)
                lineTo(766f, 357f)
                lineTo(721f, 357f)
                lineTo(721f, 528f)
                lineTo(598f, 357f)
                lineTo(553f, 357f)
                lineTo(553f, 603f)
                close()
                moveTo(243f, 464f)
                lineTo(243f, 407f)
                lineTo(343f, 407f)
                lineTo(343f, 464f)
                lineTo(243f, 464f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _FiberPin!!
    }

@Suppress("ObjectPropertyName")
private var _FiberPin: ImageVector? = null
