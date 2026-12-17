package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.FamilyLink: ImageVector
    get() {
        if (_FamilyLink != null) {
            return _FamilyLink!!
        }
        _FamilyLink = ImageVector.Builder(
            name = "FamilyLink",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 913f)
                quadTo(352f, 913f, 313f, 884.5f)
                quadTo(274f, 856f, 256f, 808f)
                quadTo(246f, 781f, 227.5f, 765.5f)
                quadTo(209f, 750f, 186f, 750f)
                quadTo(169f, 750f, 152.5f, 757.5f)
                quadTo(136f, 765f, 121f, 779f)
                lineTo(80f, 736f)
                quadTo(102f, 714f, 129.5f, 702f)
                quadTo(157f, 690f, 186f, 690f)
                quadTo(228f, 690f, 262.5f, 717f)
                quadTo(297f, 744f, 315f, 791f)
                quadTo(326f, 820f, 349f, 836.5f)
                quadTo(372f, 853f, 400f, 853f)
                quadTo(419f, 853f, 435.5f, 846f)
                quadTo(452f, 839f, 463f, 827f)
                lineTo(142f, 373f)
                lineTo(500f, 15f)
                lineTo(858f, 373f)
                lineTo(516f, 857f)
                quadTo(497f, 883f, 466.5f, 898f)
                quadTo(436f, 913f, 400f, 913f)
                close()
                moveTo(500f, 777f)
                lineTo(780f, 380f)
                lineTo(500f, 100f)
                lineTo(220f, 380f)
                lineTo(500f, 777f)
                close()
                moveTo(500f, 438f)
                close()
            }
        }.build()
        return _FamilyLink!!
    }

@Suppress("ObjectPropertyName")
private var _FamilyLink: ImageVector? = null
