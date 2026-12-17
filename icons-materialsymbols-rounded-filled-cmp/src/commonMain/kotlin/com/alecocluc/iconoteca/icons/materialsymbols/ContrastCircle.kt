package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ContrastCircle: ImageVector
    get() {
        if (_ContrastCircle != null) {
            return _ContrastCircle!!
        }
        _ContrastCircle = ImageVector.Builder(
            name = "ContrastCircle",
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
                moveTo(479.81f, 820f)
                quadTo(622f, 820f, 721f, 721.19f)
                quadTo(820f, 622.37f, 820f, 480f)
                quadTo(820f, 412f, 794.5f, 350f)
                quadTo(769f, 288f, 721f, 240f)
                lineTo(240f, 720f)
                quadTo(287.75f, 767.87f, 349.83f, 793.94f)
                quadTo(411.9f, 820f, 479.81f, 820f)
                close()
                moveTo(514f, 641f)
                quadTo(503.17f, 641f, 496.08f, 633.88f)
                quadTo(489f, 626.77f, 489f, 615.88f)
                quadTo(489f, 605f, 496.08f, 598f)
                quadTo(503.17f, 591f, 514f, 591f)
                lineTo(660f, 591f)
                quadTo(670.83f, 591f, 677.92f, 598.12f)
                quadTo(685f, 605.23f, 685f, 616.12f)
                quadTo(685f, 627f, 677.92f, 634f)
                quadTo(670.83f, 641f, 660f, 641f)
                lineTo(514f, 641f)
                close()
                moveTo(324f, 373f)
                lineTo(324f, 435f)
                quadTo(324f, 445.83f, 331.12f, 452.92f)
                quadTo(338.23f, 460f, 349.12f, 460f)
                quadTo(360f, 460f, 367f, 452.92f)
                quadTo(374f, 445.83f, 374f, 435f)
                lineTo(374f, 373f)
                lineTo(437f, 373f)
                quadTo(447.83f, 373f, 454.92f, 365.88f)
                quadTo(462f, 358.77f, 462f, 347.88f)
                quadTo(462f, 337f, 454.92f, 330f)
                quadTo(447.83f, 323f, 437f, 323f)
                lineTo(374f, 323f)
                lineTo(374f, 261f)
                quadTo(374f, 250.17f, 366.88f, 243.08f)
                quadTo(359.77f, 236f, 348.88f, 236f)
                quadTo(338f, 236f, 331f, 243.08f)
                quadTo(324f, 250.17f, 324f, 261f)
                lineTo(324f, 323f)
                lineTo(262f, 323f)
                quadTo(251.17f, 323f, 244.08f, 330.12f)
                quadTo(237f, 337.23f, 237f, 348.12f)
                quadTo(237f, 359f, 244.08f, 366f)
                quadTo(251.17f, 373f, 262f, 373f)
                lineTo(324f, 373f)
                close()
            }
        }.build()
        return _ContrastCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ContrastCircle: ImageVector? = null
