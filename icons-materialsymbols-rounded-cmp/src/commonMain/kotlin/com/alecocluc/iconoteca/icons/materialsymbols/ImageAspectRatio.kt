package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.ImageAspectRatio: ImageVector
    get() {
        if (_ImageAspectRatio != null) {
            return _ImageAspectRatio!!
        }
        _ImageAspectRatio = ImageVector.Builder(
            name = "ImageAspectRatio",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                moveTo(292.5f, 452.32f)
                quadTo(301f, 443.65f, 301f, 430.82f)
                quadTo(301f, 418f, 292.32f, 409.5f)
                quadTo(283.65f, 401f, 270.82f, 401f)
                quadTo(258f, 401f, 249.5f, 409.68f)
                quadTo(241f, 418.35f, 241f, 431.18f)
                quadTo(241f, 444f, 249.68f, 452.5f)
                quadTo(258.35f, 461f, 271.18f, 461f)
                quadTo(284f, 461f, 292.5f, 452.32f)
                close()
                moveTo(462.5f, 452.32f)
                quadTo(471f, 443.65f, 471f, 430.82f)
                quadTo(471f, 418f, 462.32f, 409.5f)
                quadTo(453.65f, 401f, 440.82f, 401f)
                quadTo(428f, 401f, 419.5f, 409.68f)
                quadTo(411f, 418.35f, 411f, 431.18f)
                quadTo(411f, 444f, 419.68f, 452.5f)
                quadTo(428.35f, 461f, 441.18f, 461f)
                quadTo(454f, 461f, 462.5f, 452.32f)
                close()
                moveTo(630.5f, 452.32f)
                quadTo(639f, 443.65f, 639f, 430.82f)
                quadTo(639f, 418f, 630.32f, 409.5f)
                quadTo(621.65f, 401f, 608.82f, 401f)
                quadTo(596f, 401f, 587.5f, 409.68f)
                quadTo(579f, 418.35f, 579f, 431.18f)
                quadTo(579f, 444f, 587.68f, 452.5f)
                quadTo(596.35f, 461f, 609.18f, 461f)
                quadTo(622f, 461f, 630.5f, 452.32f)
                close()
                moveTo(630.5f, 627.32f)
                quadTo(639f, 618.65f, 639f, 605.82f)
                quadTo(639f, 593f, 630.32f, 584.5f)
                quadTo(621.65f, 576f, 608.82f, 576f)
                quadTo(596f, 576f, 587.5f, 584.68f)
                quadTo(579f, 593.35f, 579f, 606.18f)
                quadTo(579f, 619f, 587.68f, 627.5f)
                quadTo(596.35f, 636f, 609.18f, 636f)
                quadTo(622f, 636f, 630.5f, 627.32f)
                close()
            }
        }.build()
        return _ImageAspectRatio!!
    }

@Suppress("ObjectPropertyName")
private var _ImageAspectRatio: ImageVector? = null
