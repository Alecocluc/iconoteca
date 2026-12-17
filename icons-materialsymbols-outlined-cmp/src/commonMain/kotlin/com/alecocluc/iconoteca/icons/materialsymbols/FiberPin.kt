package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FiberPin: ImageVector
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
                lineTo(343f, 514f)
                quadTo(366f, 514f, 379.5f, 499.62f)
                quadTo(393f, 485.25f, 393f, 464f)
                lineTo(393f, 407f)
                quadTo(393f, 385.75f, 379.5f, 371.37f)
                quadTo(366f, 357f, 343f, 357f)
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
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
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
