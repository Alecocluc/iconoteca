package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LiveHelp: ImageVector
    get() {
        if (_LiveHelp != null) {
            return _LiveHelp!!
        }
        _LiveHelp = ImageVector.Builder(
            name = "LiveHelp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 920f)
                lineTo(360f, 800f)
                lineTo(180f, 800f)
                quadTo(156f, 800f, 138f, 781.5f)
                quadTo(120f, 763f, 120f, 740f)
                lineTo(120f, 140f)
                quadTo(120f, 116f, 138f, 98f)
                quadTo(156f, 80f, 180f, 80f)
                lineTo(780f, 80f)
                quadTo(803f, 80f, 821.5f, 98f)
                quadTo(840f, 116f, 840f, 140f)
                lineTo(840f, 740f)
                quadTo(840f, 763f, 821.5f, 781.5f)
                quadTo(803f, 800f, 780f, 800f)
                lineTo(600f, 800f)
                lineTo(480f, 920f)
                close()
                moveTo(486f, 675f)
                quadTo(502f, 675f, 513f, 664f)
                quadTo(524f, 653f, 524f, 637f)
                quadTo(524f, 621f, 513f, 610f)
                quadTo(502f, 599f, 486f, 599f)
                quadTo(470f, 599f, 459f, 610f)
                quadTo(448f, 621f, 448f, 637f)
                quadTo(448f, 653f, 459f, 664f)
                quadTo(470f, 675f, 486f, 675f)
                close()
                moveTo(453f, 527f)
                lineTo(510f, 527f)
                quadTo(510f, 512f, 512f, 500.5f)
                quadTo(514f, 489f, 519f, 478f)
                quadTo(524f, 467f, 533f, 456f)
                quadTo(542f, 445f, 555f, 432f)
                quadTo(588f, 399f, 601f, 373.5f)
                quadTo(614f, 348f, 614f, 320f)
                quadTo(614f, 267f, 580f, 236f)
                quadTo(546f, 205f, 488f, 205f)
                quadTo(437f, 205f, 400.5f, 229.5f)
                quadTo(364f, 254f, 347f, 297f)
                lineTo(400f, 319f)
                quadTo(414f, 291f, 436f, 276.5f)
                quadTo(458f, 262f, 488f, 262f)
                quadTo(520f, 262f, 538.5f, 278f)
                quadTo(557f, 294f, 557f, 322f)
                quadTo(557f, 342f, 546f, 360.5f)
                quadTo(535f, 379f, 509f, 404f)
                quadTo(492f, 420f, 481.5f, 433f)
                quadTo(471f, 446f, 464f, 460f)
                quadTo(458f, 474f, 455.5f, 490f)
                quadTo(453f, 506f, 453f, 527f)
                close()
            }
        }.build()
        return _LiveHelp!!
    }

@Suppress("ObjectPropertyName")
private var _LiveHelp: ImageVector? = null
