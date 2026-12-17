package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ResetImage: ImageVector
    get() {
        if (_ResetImage != null) {
            return _ResetImage!!
        }
        _ResetImage = ImageVector.Builder(
            name = "ResetImage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 380f)
                lineTo(120f, 150f)
                lineTo(180f, 150f)
                lineTo(180f, 281f)
                quadTo(228f, 208f, 307f, 164f)
                quadTo(386f, 120f, 480f, 120f)
                quadTo(608f, 120f, 704f, 195.5f)
                quadTo(800f, 271f, 829f, 380f)
                lineTo(767f, 380f)
                quadTo(738f, 296f, 660f, 238f)
                quadTo(582f, 180f, 480f, 180f)
                quadTo(399f, 180f, 332.5f, 218.5f)
                quadTo(266f, 257f, 226f, 320f)
                lineTo(350f, 320f)
                lineTo(350f, 380f)
                lineTo(120f, 380f)
                close()
                moveTo(236f, 723f)
                lineTo(725f, 723f)
                lineTo(578f, 527f)
                lineTo(446f, 698f)
                lineTo(353f, 571f)
                lineTo(236f, 723f)
                close()
                moveTo(180f, 880f)
                quadTo(155f, 880f, 137.5f, 862.5f)
                quadTo(120f, 845f, 120f, 820f)
                lineTo(120f, 460f)
                lineTo(180f, 460f)
                lineTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 460f)
                lineTo(840f, 460f)
                lineTo(840f, 820f)
                quadTo(840f, 845f, 822.5f, 862.5f)
                quadTo(805f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
            }
        }.build()
        return _ResetImage!!
    }

@Suppress("ObjectPropertyName")
private var _ResetImage: ImageVector? = null
