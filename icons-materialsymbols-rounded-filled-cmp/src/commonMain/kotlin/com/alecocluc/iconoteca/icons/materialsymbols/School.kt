package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.School: ImageVector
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
                moveTo(860f, 647f)
                lineTo(860f, 395f)
                lineTo(508f, 585f)
                quadTo(494f, 593f, 479f, 592.5f)
                quadTo(464f, 592f, 450f, 584f)
                lineTo(88f, 386f)
                quadTo(80f, 381f, 76.5f, 374.5f)
                quadTo(73f, 368f, 73f, 360f)
                quadTo(73f, 352f, 76.5f, 345.5f)
                quadTo(80f, 339f, 88f, 334f)
                lineTo(450f, 136f)
                quadTo(457f, 132f, 464f, 130f)
                quadTo(471f, 128f, 479f, 128f)
                quadTo(487f, 128f, 494f, 130f)
                quadTo(501f, 132f, 508f, 136f)
                lineTo(904f, 351f)
                quadTo(912f, 355f, 916f, 362.5f)
                quadTo(920f, 370f, 920f, 378f)
                lineTo(920f, 647f)
                quadTo(920f, 660f, 911.5f, 668.5f)
                quadTo(903f, 677f, 890f, 677f)
                quadTo(877f, 677f, 868.5f, 668.5f)
                quadTo(860f, 660f, 860f, 647f)
                close()
                moveTo(450f, 824f)
                lineTo(220f, 698f)
                quadTo(206f, 690f, 197.5f, 676f)
                quadTo(189f, 662f, 189f, 645f)
                lineTo(189f, 471f)
                lineTo(450f, 614f)
                quadTo(464f, 622f, 479f, 622f)
                quadTo(494f, 622f, 508f, 614f)
                lineTo(769f, 471f)
                lineTo(769f, 645f)
                quadTo(769f, 662f, 760.5f, 676f)
                quadTo(752f, 690f, 738f, 698f)
                lineTo(508f, 824f)
                quadTo(501f, 828f, 494f, 830f)
                quadTo(487f, 832f, 479f, 832f)
                quadTo(471f, 832f, 464f, 830f)
                quadTo(457f, 828f, 450f, 824f)
                close()
            }
        }.build()
        return _School!!
    }

@Suppress("ObjectPropertyName")
private var _School: ImageVector? = null
