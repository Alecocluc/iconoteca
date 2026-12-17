package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.BuildCircle: ImageVector
    get() {
        if (_BuildCircle != null) {
            return _BuildCircle!!
        }
        _BuildCircle = ImageVector.Builder(
            name = "BuildCircle",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(643f, 687f)
                lineTo(687f, 646f)
                quadTo(694f, 639f, 694f, 630.5f)
                quadTo(694f, 622f, 687f, 615f)
                lineTo(535f, 463f)
                quadTo(540f, 449f, 543f, 436f)
                quadTo(546f, 423f, 546f, 409f)
                quadTo(546f, 351f, 505f, 310f)
                quadTo(464f, 269f, 406f, 269f)
                quadTo(395f, 269f, 385f, 270.5f)
                quadTo(375f, 272f, 365f, 276f)
                quadTo(356f, 281f, 352f, 289f)
                quadTo(348f, 297f, 354f, 303f)
                lineTo(427f, 375f)
                lineTo(373f, 426f)
                lineTo(302f, 356f)
                quadTo(297f, 351f, 289f, 352f)
                quadTo(281f, 353f, 278f, 361f)
                quadTo(273f, 372f, 271f, 384.5f)
                quadTo(269f, 397f, 269f, 409f)
                quadTo(269f, 466f, 309f, 505.5f)
                quadTo(349f, 545f, 406f, 545f)
                quadTo(420f, 545f, 433.5f, 542.5f)
                quadTo(447f, 540f, 461f, 535f)
                lineTo(612f, 687f)
                quadTo(618f, 693f, 627.5f, 693f)
                quadTo(637f, 693f, 643f, 687f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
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
                moveTo(480f, 820f)
                quadTo(622f, 820f, 721f, 720.5f)
                quadTo(820f, 621f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _BuildCircle!!
    }

@Suppress("ObjectPropertyName")
private var _BuildCircle: ImageVector? = null
