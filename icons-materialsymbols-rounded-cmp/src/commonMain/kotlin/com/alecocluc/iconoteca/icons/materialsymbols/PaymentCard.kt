package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.PaymentCard: ImageVector
    get() {
        if (_PaymentCard != null) {
            return _PaymentCard!!
        }
        _PaymentCard = ImageVector.Builder(
            name = "PaymentCard",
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
                moveTo(250f, 660f)
                lineTo(525f, 660f)
                quadTo(542f, 660f, 550.5f, 645.5f)
                quadTo(559f, 631f, 551f, 616f)
                lineTo(389f, 316f)
                quadTo(385.39f, 308f, 378.17f, 304f)
                quadTo(370.94f, 300f, 363f, 300f)
                lineTo(250f, 300f)
                quadTo(237.25f, 300f, 228.63f, 308.62f)
                quadTo(220f, 317.25f, 220f, 330f)
                lineTo(220f, 630f)
                quadTo(220f, 642.75f, 228.63f, 651.37f)
                quadTo(237.25f, 660f, 250f, 660f)
                close()
                moveTo(593f, 405f)
                lineTo(688f, 405f)
                quadTo(710.1f, 405f, 725.05f, 389.5f)
                quadTo(740f, 374f, 740f, 351.93f)
                quadTo(740f, 329.86f, 724.5f, 314.93f)
                quadTo(709f, 300f, 687f, 300f)
                lineTo(592f, 300f)
                quadTo(569.9f, 300f, 554.95f, 314.93f)
                quadTo(540f, 329.86f, 540f, 351.93f)
                quadTo(540f, 374f, 555.5f, 389.5f)
                quadTo(571f, 405f, 593f, 405f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _PaymentCard!!
    }

@Suppress("ObjectPropertyName")
private var _PaymentCard: ImageVector? = null
