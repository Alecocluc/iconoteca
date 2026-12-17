package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PowerSettingsCircle: ImageVector
    get() {
        if (_PowerSettingsCircle != null) {
            return _PowerSettingsCircle!!
        }
        _PowerSettingsCircle = ImageVector.Builder(
            name = "PowerSettingsCircle",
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
                moveTo(721f, 721f)
                quadTo(820f, 622f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(338f, 140f, 239f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 622f, 239f, 721f)
                quadTo(338f, 820f, 480f, 820f)
                quadTo(622f, 820f, 721f, 721f)
                close()
                moveTo(650f, 650f)
                quadTo(720f, 580f, 720f, 480f)
                quadTo(720f, 429f, 701f, 385.5f)
                quadTo(682f, 342f, 650f, 310f)
                lineTo(608f, 352f)
                quadTo(633f, 376f, 646.5f, 409f)
                quadTo(660f, 442f, 660f, 480f)
                quadTo(660f, 555f, 607.5f, 607.5f)
                quadTo(555f, 660f, 480f, 660f)
                quadTo(405f, 660f, 352.5f, 607.5f)
                quadTo(300f, 555f, 300f, 480f)
                quadTo(300f, 442f, 314.5f, 409f)
                quadTo(329f, 376f, 353f, 352f)
                lineTo(310f, 310f)
                quadTo(278f, 342f, 259f, 385.5f)
                quadTo(240f, 429f, 240f, 480f)
                quadTo(240f, 580f, 310f, 650f)
                quadTo(380f, 720f, 480f, 720f)
                quadTo(580f, 720f, 650f, 650f)
                close()
                moveTo(450f, 480f)
                lineTo(510f, 480f)
                lineTo(510f, 240f)
                lineTo(450f, 240f)
                lineTo(450f, 480f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _PowerSettingsCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PowerSettingsCircle: ImageVector? = null
