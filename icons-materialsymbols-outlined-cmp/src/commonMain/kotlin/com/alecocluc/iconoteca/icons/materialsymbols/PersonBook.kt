package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PersonBook: ImageVector
    get() {
        if (_PersonBook != null) {
            return _PersonBook!!
        }
        _PersonBook = ImageVector.Builder(
            name = "PersonBook",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 718f)
                quadTo(413f, 718f, 351f, 741.5f)
                quadTo(289f, 765f, 235f, 811f)
                lineTo(235f, 820f)
                lineTo(725f, 820f)
                lineTo(725f, 811f)
                quadTo(671f, 765f, 609f, 741.5f)
                quadTo(547f, 718f, 480f, 718f)
                close()
                moveTo(619.5f, 682.5f)
                quadTo(685f, 707f, 740f, 749f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 749f)
                quadTo(275f, 707f, 340.5f, 682.5f)
                quadTo(406f, 658f, 480f, 658f)
                quadTo(554f, 658f, 619.5f, 682.5f)
                close()
                moveTo(427f, 496f)
                quadTo(404f, 473f, 404f, 441f)
                quadTo(404f, 409f, 427f, 386f)
                quadTo(450f, 363f, 482f, 363f)
                quadTo(514f, 363f, 537f, 386f)
                quadTo(560f, 409f, 560f, 441f)
                quadTo(560f, 473f, 537f, 496f)
                quadTo(514f, 519f, 482f, 519f)
                quadTo(450f, 519f, 427f, 496f)
                close()
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                close()
                moveTo(580f, 539f)
                quadTo(620f, 499f, 620f, 441f)
                quadTo(620f, 383f, 580f, 343f)
                quadTo(540f, 303f, 482f, 303f)
                quadTo(424f, 303f, 384f, 343f)
                quadTo(344f, 383f, 344f, 441f)
                quadTo(344f, 499f, 384f, 539f)
                quadTo(424f, 579f, 482f, 579f)
                quadTo(540f, 579f, 580f, 539f)
                close()
                moveTo(480f, 441f)
                close()
            }
        }.build()
        return _PersonBook!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBook: ImageVector? = null
