package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EvShadow: ImageVector
    get() {
        if (_EvShadow != null) {
            return _EvShadow!!
        }
        _EvShadow = ImageVector.Builder(
            name = "EvShadow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 479.5f)
                quadTo(140f, 620f, 237.5f, 719f)
                quadTo(335f, 818f, 475f, 820f)
                quadTo(389f, 766f, 337f, 677.5f)
                quadTo(285f, 589f, 285f, 480f)
                quadTo(285f, 371f, 337.5f, 282.5f)
                quadTo(390f, 194f, 476f, 140f)
                quadTo(336f, 142f, 238f, 240.5f)
                quadTo(140f, 339f, 140f, 479.5f)
                close()
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
            }
        }.build()
        return _EvShadow!!
    }

@Suppress("ObjectPropertyName")
private var _EvShadow: ImageVector? = null
