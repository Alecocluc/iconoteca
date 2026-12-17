package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.School: ImageVector
    get() {
        if (_School != null) {
            return _School!!
        }
        _School = ImageVector.Builder(
            name = "School",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 698f)
                quadTo(206f, 690f, 197.5f, 676.12f)
                quadTo(189f, 662.25f, 189f, 645f)
                lineTo(189f, 441f)
                lineTo(89f, 386f)
                quadTo(81f, 381f, 77f, 374.47f)
                quadTo(73f, 367.95f, 73f, 359.97f)
                quadTo(73f, 352f, 77f, 345.5f)
                quadTo(81f, 339f, 89f, 334f)
                lineTo(450f, 136f)
                quadTo(457f, 132f, 464f, 130.5f)
                quadTo(471f, 129f, 479f, 129f)
                quadTo(487f, 129f, 494f, 130.5f)
                quadTo(501f, 132f, 508f, 136f)
                lineTo(904f, 351f)
                quadTo(912f, 356f, 916f, 362.97f)
                quadTo(920f, 369.93f, 920f, 378f)
                lineTo(920f, 647f)
                quadTo(920f, 659.75f, 911.32f, 668.37f)
                quadTo(902.65f, 677f, 889.82f, 677f)
                quadTo(877f, 677f, 868.5f, 668.37f)
                quadTo(860f, 659.75f, 860f, 647f)
                lineTo(860f, 395f)
                lineTo(769f, 441f)
                lineTo(769f, 645f)
                quadTo(769f, 662.25f, 760.5f, 676.12f)
                quadTo(752f, 690f, 738f, 698f)
                lineTo(508f, 824f)
                quadTo(501f, 828f, 494f, 829.5f)
                quadTo(487f, 831f, 479f, 831f)
                quadTo(471f, 831f, 464f, 829.5f)
                quadTo(457f, 828f, 450f, 824f)
                lineTo(220f, 698f)
                close()
                moveTo(479f, 532f)
                lineTo(794f, 360f)
                lineTo(479f, 191f)
                lineTo(166f, 360f)
                lineTo(479f, 532f)
                close()
                moveTo(479f, 772f)
                lineTo(709f, 645f)
                lineTo(709f, 477f)
                lineTo(508f, 585f)
                quadTo(501f, 589f, 494f, 590.5f)
                quadTo(487f, 592f, 479f, 592f)
                quadTo(471f, 592f, 464.5f, 590.5f)
                quadTo(458f, 589f, 451f, 585f)
                lineTo(249f, 475f)
                lineTo(249f, 645f)
                lineTo(479f, 772f)
                close()
                moveTo(480f, 532f)
                close()
                moveTo(479f, 622f)
                close()
                moveTo(479f, 622f)
                close()
            }
        }.build()
        return _School!!
    }

@Suppress("ObjectPropertyName")
private var _School: ImageVector? = null
