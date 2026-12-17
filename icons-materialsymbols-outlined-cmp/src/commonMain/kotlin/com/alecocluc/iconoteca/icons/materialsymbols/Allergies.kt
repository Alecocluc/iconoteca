package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Allergies: ImageVector
    get() {
        if (_Allergies != null) {
            return _Allergies!!
        }
        _Allergies = ImageVector.Builder(
            name = "Allergies",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(390f, 710f)
                lineTo(450f, 710f)
                lineTo(450f, 433f)
                lineTo(371f, 275f)
                lineTo(318f, 302f)
                lineTo(390f, 447f)
                lineTo(390f, 710f)
                close()
                moveTo(510f, 710f)
                lineTo(570f, 710f)
                lineTo(570f, 447f)
                lineTo(642f, 302f)
                lineTo(589f, 275f)
                lineTo(510f, 433f)
                lineTo(510f, 710f)
                close()
                moveTo(671f, 525f)
                lineTo(742f, 383f)
                lineTo(689f, 356f)
                lineTo(618f, 498f)
                lineTo(671f, 525f)
                close()
                moveTo(289f, 524f)
                lineTo(342f, 497f)
                lineTo(271f, 355f)
                lineTo(218f, 382f)
                lineTo(289f, 524f)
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
        return _Allergies!!
    }

@Suppress("ObjectPropertyName")
private var _Allergies: ImageVector? = null
