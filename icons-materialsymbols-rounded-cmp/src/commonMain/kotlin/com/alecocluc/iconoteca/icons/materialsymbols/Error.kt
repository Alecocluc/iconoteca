package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Error: ImageVector
    get() {
        if (_Error != null) {
            return _Error!!
        }
        _Error = ImageVector.Builder(
            name = "Error",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(503.5f, 670.52f)
                quadTo(513f, 661.04f, 513f, 647.02f)
                quadTo(513f, 633f, 503.52f, 623.5f)
                quadTo(494.04f, 614f, 480.02f, 614f)
                quadTo(466f, 614f, 456.5f, 623.48f)
                quadTo(447f, 632.96f, 447f, 646.98f)
                quadTo(447f, 661f, 456.48f, 670.5f)
                quadTo(465.96f, 680f, 479.98f, 680f)
                quadTo(494f, 680f, 503.5f, 670.52f)
                close()
                moveTo(504.5f, 518.37f)
                quadTo(513f, 509.75f, 513f, 497f)
                lineTo(513f, 304f)
                quadTo(513f, 291.25f, 504.32f, 282.62f)
                quadTo(495.65f, 274f, 482.82f, 274f)
                quadTo(470f, 274f, 461.5f, 282.62f)
                quadTo(453f, 291.25f, 453f, 304f)
                lineTo(453f, 497f)
                quadTo(453f, 509.75f, 461.68f, 518.37f)
                quadTo(470.35f, 527f, 483.18f, 527f)
                quadTo(496f, 527f, 504.5f, 518.37f)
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
        return _Error!!
    }

@Suppress("ObjectPropertyName")
private var _Error: ImageVector? = null
