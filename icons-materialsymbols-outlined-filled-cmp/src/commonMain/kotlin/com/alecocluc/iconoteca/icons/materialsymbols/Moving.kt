package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Moving: ImageVector
    get() {
        if (_Moving != null) {
            return _Moving!!
        }
        _Moving = ImageVector.Builder(
            name = "Moving",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(122f, 720f)
                lineTo(80f, 678f)
                lineTo(299f, 459f)
                quadTo(331f, 427f, 377f, 427f)
                quadTo(423f, 427f, 455f, 459f)
                lineTo(501f, 505f)
                quadTo(516f, 520f, 536.5f, 520f)
                quadTo(557f, 520f, 572f, 505f)
                lineTo(777f, 300f)
                lineTo(660f, 300f)
                lineTo(660f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 460f)
                lineTo(820f, 460f)
                lineTo(820f, 343f)
                lineTo(614f, 548f)
                quadTo(582f, 580f, 536f, 580f)
                quadTo(490f, 580f, 458f, 548f)
                lineTo(411f, 501f)
                quadTo(397f, 487f, 376f, 487f)
                quadTo(355f, 487f, 341f, 501f)
                lineTo(122f, 720f)
                close()
            }
        }.build()
        return _Moving!!
    }

@Suppress("ObjectPropertyName")
private var _Moving: ImageVector? = null
