package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Block: ImageVector
    get() {
        if (_Block != null) {
            return _Block!!
        }
        _Block = ImageVector.Builder(
            name = "Block",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(480f, 820f)
                quadTo(541.01f, 820f, 597.51f, 799.5f)
                quadTo(654f, 779f, 699f, 740f)
                lineTo(220f, 261f)
                quadTo(182f, 307f, 161f, 363.17f)
                quadTo(140f, 419.34f, 140f, 480f)
                quadTo(140f, 622.37f, 238.81f, 721.19f)
                quadTo(337.63f, 820f, 480f, 820f)
                close()
                moveTo(739f, 699f)
                quadTo(776f, 654f, 798f, 597.51f)
                quadTo(820f, 541.01f, 820f, 480f)
                quadTo(820f, 337.62f, 721.19f, 238.81f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(419.34f, 140f, 363.17f, 161f)
                quadTo(307f, 182f, 261f, 221f)
                lineTo(739f, 699f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Block!!
    }

@Suppress("ObjectPropertyName")
private var _Block: ImageVector? = null
