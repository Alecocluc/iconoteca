package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AddCircle: ImageVector
    get() {
        if (_AddCircle != null) {
            return _AddCircle!!
        }
        _AddCircle = ImageVector.Builder(
            name = "AddCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(453f, 514f)
                lineTo(453f, 650f)
                quadTo(453f, 662.75f, 461.68f, 671.37f)
                quadTo(470.35f, 680f, 483.18f, 680f)
                quadTo(496f, 680f, 504.5f, 671.37f)
                quadTo(513f, 662.75f, 513f, 650f)
                lineTo(513f, 514f)
                lineTo(650f, 514f)
                quadTo(662.75f, 514f, 671.38f, 505.32f)
                quadTo(680f, 496.65f, 680f, 483.82f)
                quadTo(680f, 471f, 671.38f, 462.5f)
                quadTo(662.75f, 454f, 650f, 454f)
                lineTo(513f, 454f)
                lineTo(513f, 310f)
                quadTo(513f, 297.25f, 504.32f, 288.62f)
                quadTo(495.65f, 280f, 482.82f, 280f)
                quadTo(470f, 280f, 461.5f, 288.62f)
                quadTo(453f, 297.25f, 453f, 310f)
                lineTo(453f, 454f)
                lineTo(310f, 454f)
                quadTo(297.25f, 454f, 288.63f, 462.68f)
                quadTo(280f, 471.35f, 280f, 484.18f)
                quadTo(280f, 497f, 288.63f, 505.5f)
                quadTo(297.25f, 514f, 310f, 514f)
                lineTo(453f, 514f)
                close()
                moveTo(480.27f, 880f)
                quadTo(397.53f, 880f, 324.77f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635.16f)
                quadTo(80f, 562.32f, 80f, 479.5f)
                quadTo(80f, 396.68f, 111.5f, 323.84f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 324.84f, 111.5f)
                quadTo(397.68f, 80f, 480.5f, 80f)
                quadTo(563.32f, 80f, 636.16f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 479.73f)
                quadTo(880f, 562.47f, 848.5f, 635.23f)
                quadTo(817f, 708f, 763f, 762.32f)
                quadTo(709f, 816.63f, 636f, 848.32f)
                quadTo(563f, 880f, 480.27f, 880f)
                close()
                moveTo(480.5f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 479.5f)
                quadTo(820f, 338f, 721.19f, 239f)
                quadTo(622.38f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 238.81f)
                quadTo(140f, 337.62f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480.5f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _AddCircle!!
    }

@Suppress("ObjectPropertyName")
private var _AddCircle: ImageVector? = null
