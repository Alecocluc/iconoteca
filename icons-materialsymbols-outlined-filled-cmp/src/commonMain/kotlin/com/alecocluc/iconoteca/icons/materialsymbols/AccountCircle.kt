package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AccountCircle: ImageVector
    get() {
        if (_AccountCircle != null) {
            return _AccountCircle!!
        }
        _AccountCircle = ImageVector.Builder(
            name = "AccountCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 705f)
                quadTo(285f, 665f, 346.5f, 644.5f)
                quadTo(408f, 624f, 480f, 624f)
                quadTo(552f, 624f, 614f, 644.5f)
                quadTo(676f, 665f, 739f, 705f)
                quadTo(783f, 651f, 801.5f, 596f)
                quadTo(820f, 541f, 820f, 480f)
                quadTo(820f, 335f, 722.5f, 237.5f)
                quadTo(625f, 140f, 480f, 140f)
                quadTo(335f, 140f, 237.5f, 237.5f)
                quadTo(140f, 335f, 140f, 480f)
                quadTo(140f, 541f, 159f, 596f)
                quadTo(178f, 651f, 222f, 705f)
                close()
                moveTo(382.5f, 470.5f)
                quadTo(343f, 431f, 343f, 373f)
                quadTo(343f, 315f, 382.5f, 275.5f)
                quadTo(422f, 236f, 480f, 236f)
                quadTo(538f, 236f, 577.5f, 275.5f)
                quadTo(617f, 315f, 617f, 373f)
                quadTo(617f, 431f, 577.5f, 470.5f)
                quadTo(538f, 510f, 480f, 510f)
                quadTo(422f, 510f, 382.5f, 470.5f)
                close()
                moveTo(480f, 880f)
                quadTo(396f, 880f, 323f, 848.5f)
                quadTo(250f, 817f, 196f, 762.5f)
                quadTo(142f, 708f, 111f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _AccountCircle!!
    }

@Suppress("ObjectPropertyName")
private var _AccountCircle: ImageVector? = null
