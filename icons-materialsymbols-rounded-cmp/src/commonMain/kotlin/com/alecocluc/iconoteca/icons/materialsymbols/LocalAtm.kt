package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.LocalAtm: ImageVector
    get() {
        if (_LocalAtm != null) {
            return _LocalAtm!!
        }
        _LocalAtm = ImageVector.Builder(
            name = "LocalAtm",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(535f, 581f)
                lineTo(395f, 581f)
                quadTo(382.25f, 581f, 373.63f, 589.68f)
                quadTo(365f, 598.35f, 365f, 611.18f)
                quadTo(365f, 624f, 373.63f, 632.5f)
                quadTo(382.25f, 641f, 395f, 641f)
                lineTo(453f, 641f)
                lineTo(453f, 656f)
                quadTo(453f, 668.75f, 461.68f, 677.37f)
                quadTo(470.35f, 686f, 483.18f, 686f)
                quadTo(496f, 686f, 504.5f, 677.37f)
                quadTo(513f, 668.75f, 513f, 656f)
                lineTo(513f, 641f)
                lineTo(561f, 641f)
                quadTo(576f, 641f, 585.5f, 629.5f)
                quadTo(595f, 618f, 595f, 601.77f)
                lineTo(595f, 487.23f)
                quadTo(595f, 471f, 585.5f, 459.5f)
                quadTo(576f, 448f, 561f, 448f)
                lineTo(425f, 448f)
                lineTo(425f, 379f)
                lineTo(565f, 379f)
                quadTo(577.75f, 379f, 586.38f, 370.32f)
                quadTo(595f, 361.65f, 595f, 348.82f)
                quadTo(595f, 336f, 586.38f, 327.5f)
                quadTo(577.75f, 319f, 565f, 319f)
                lineTo(513f, 319f)
                lineTo(513f, 304f)
                quadTo(513f, 291.25f, 504.32f, 282.62f)
                quadTo(495.65f, 274f, 482.82f, 274f)
                quadTo(470f, 274f, 461.5f, 282.62f)
                quadTo(453f, 291.25f, 453f, 304f)
                lineTo(453f, 319f)
                lineTo(404f, 319f)
                quadTo(387.42f, 319f, 376.21f, 330.5f)
                quadTo(365f, 342f, 365f, 359f)
                lineTo(365f, 473f)
                quadTo(365f, 487.87f, 376.5f, 497.94f)
                quadTo(388f, 508f, 404f, 508f)
                lineTo(535f, 508f)
                lineTo(535f, 581f)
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
        return _LocalAtm!!
    }

@Suppress("ObjectPropertyName")
private var _LocalAtm: ImageVector? = null
