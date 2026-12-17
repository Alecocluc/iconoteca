package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WrongLocation: ImageVector
    get() {
        if (_WrongLocation != null) {
            return _WrongLocation!!
        }
        _WrongLocation = ImageVector.Builder(
            name = "WrongLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(319f, 743f, 239.5f, 625.5f)
                quadTo(160f, 508f, 160f, 408f)
                quadTo(160f, 258f, 256.5f, 169f)
                quadTo(353f, 80f, 480f, 80f)
                quadTo(496f, 80f, 512f, 82f)
                quadTo(528f, 84f, 544f, 87f)
                lineTo(544f, 148f)
                quadTo(528.33f, 144f, 512.67f, 142f)
                quadTo(497f, 140f, 480f, 140f)
                quadTo(370.58f, 140f, 295.29f, 215.1f)
                quadTo(220f, 290.21f, 220f, 408f)
                quadTo(220f, 483f, 285f, 581.5f)
                quadTo(350f, 680f, 480f, 801f)
                quadTo(613f, 680f, 676.5f, 581.5f)
                quadTo(740f, 483f, 740f, 408f)
                quadTo(740f, 400f, 739.5f, 392f)
                quadTo(739f, 384f, 738f, 376f)
                lineTo(798f, 376f)
                quadTo(799f, 384f, 799.5f, 392f)
                quadTo(800f, 400f, 800f, 408f)
                quadTo(800f, 508f, 720.5f, 625.5f)
                quadTo(641f, 743f, 480f, 880f)
                close()
                moveTo(480f, 447f)
                close()
                moveTo(675f, 308f)
                lineTo(759f, 224f)
                lineTo(843f, 308f)
                lineTo(885f, 266f)
                lineTo(801f, 182f)
                lineTo(885f, 98f)
                lineTo(843f, 56f)
                lineTo(759f, 140f)
                lineTo(675f, 56f)
                lineTo(633f, 98f)
                lineTo(717f, 182f)
                lineTo(633f, 266f)
                lineTo(675f, 308f)
                close()
                moveTo(529.5f, 449.41f)
                quadTo(550f, 428.82f, 550f, 399.91f)
                quadTo(550f, 371f, 529.41f, 350.5f)
                quadTo(508.82f, 330f, 479.91f, 330f)
                quadTo(451f, 330f, 430.5f, 350.59f)
                quadTo(410f, 371.18f, 410f, 400.09f)
                quadTo(410f, 429f, 430.59f, 449.5f)
                quadTo(451.18f, 470f, 480.09f, 470f)
                quadTo(509f, 470f, 529.5f, 449.41f)
                close()
            }
        }.build()
        return _WrongLocation!!
    }

@Suppress("ObjectPropertyName")
private var _WrongLocation: ImageVector? = null
