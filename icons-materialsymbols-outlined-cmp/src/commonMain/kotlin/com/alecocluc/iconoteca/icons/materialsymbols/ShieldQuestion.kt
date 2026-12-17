package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShieldQuestion: ImageVector
    get() {
        if (_ShieldQuestion != null) {
            return _ShieldQuestion!!
        }
        _ShieldQuestion = ImageVector.Builder(
            name = "ShieldQuestion",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 879f)
                quadTo(340f, 844f, 250f, 716.5f)
                quadTo(160f, 589f, 160f, 437f)
                lineTo(160f, 199f)
                lineTo(480f, 79f)
                lineTo(800f, 199f)
                lineTo(800f, 437f)
                quadTo(800f, 589f, 710f, 716.5f)
                quadTo(620f, 844f, 480f, 879f)
                close()
                moveTo(480f, 817f)
                quadTo(595f, 779f, 667.5f, 673.5f)
                quadTo(740f, 568f, 740f, 437f)
                lineTo(740f, 241f)
                lineTo(480f, 143f)
                lineTo(220f, 241f)
                lineTo(220f, 437f)
                quadTo(220f, 568f, 292.5f, 673.5f)
                quadTo(365f, 779f, 480f, 817f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(506f, 664f)
                quadTo(517f, 653f, 517f, 638f)
                quadTo(517f, 623f, 506f, 612f)
                quadTo(495f, 601f, 480f, 601f)
                quadTo(465f, 601f, 454f, 612f)
                quadTo(443f, 623f, 443f, 638f)
                quadTo(443f, 653f, 454f, 664f)
                quadTo(465f, 675f, 480f, 675f)
                quadTo(495f, 675f, 506f, 664f)
                close()
                moveTo(455f, 551f)
                lineTo(505f, 551f)
                quadTo(505f, 536f, 506.5f, 526f)
                quadTo(508f, 516f, 512f, 508f)
                quadTo(516f, 500f, 523f, 492f)
                quadTo(530f, 484f, 541f, 473f)
                quadTo(565f, 451f, 577f, 428f)
                quadTo(589f, 405f, 589f, 382f)
                quadTo(589f, 341f, 558.5f, 313f)
                quadTo(528f, 285f, 483f, 285f)
                quadTo(445f, 285f, 414f, 306f)
                quadTo(383f, 327f, 372f, 361f)
                lineTo(417f, 379f)
                quadTo(425f, 358f, 442.5f, 345.5f)
                quadTo(460f, 333f, 483f, 333f)
                quadTo(506f, 333f, 522.5f, 348f)
                quadTo(539f, 363f, 539f, 384f)
                quadTo(539f, 399f, 530.5f, 413.5f)
                quadTo(522f, 428f, 503f, 445f)
                quadTo(486f, 460f, 478f, 470.5f)
                quadTo(470f, 481f, 465f, 492f)
                quadTo(460f, 504f, 457.5f, 518.5f)
                quadTo(455f, 533f, 455f, 551f)
                close()
            }
        }.build()
        return _ShieldQuestion!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldQuestion: ImageVector? = null
