package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.AddRowBelow: ImageVector
    get() {
        if (_AddRowBelow != null) {
            return _AddRowBelow!!
        }
        _AddRowBelow = ImageVector.Builder(
            name = "AddRowBelow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458.5f, 871.37f)
                quadTo(450f, 862.75f, 450f, 850f)
                lineTo(450f, 800f)
                lineTo(400f, 800f)
                quadTo(387.25f, 800f, 378.63f, 791.32f)
                quadTo(370f, 782.65f, 370f, 769.82f)
                quadTo(370f, 757f, 378.63f, 748.5f)
                quadTo(387.25f, 740f, 400f, 740f)
                lineTo(450f, 740f)
                lineTo(450f, 690f)
                quadTo(450f, 677.25f, 458.68f, 668.62f)
                quadTo(467.35f, 660f, 480.18f, 660f)
                quadTo(493f, 660f, 501.5f, 668.62f)
                quadTo(510f, 677.25f, 510f, 690f)
                lineTo(510f, 740f)
                lineTo(560f, 740f)
                quadTo(572.75f, 740f, 581.38f, 748.68f)
                quadTo(590f, 757.35f, 590f, 770.18f)
                quadTo(590f, 783f, 581.38f, 791.5f)
                quadTo(572.75f, 800f, 560f, 800f)
                lineTo(510f, 800f)
                lineTo(510f, 850f)
                quadTo(510f, 862.75f, 501.32f, 871.37f)
                quadTo(492.65f, 880f, 479.82f, 880f)
                quadTo(467f, 880f, 458.5f, 871.37f)
                close()
                moveTo(120f, 409f)
                lineTo(120f, 140f)
                quadTo(120f, 115.25f, 137.63f, 97.62f)
                quadTo(155.25f, 80f, 180f, 80f)
                lineTo(780f, 80f)
                quadTo(804.75f, 80f, 822.38f, 97.62f)
                quadTo(840f, 115.25f, 840f, 140f)
                lineTo(840f, 409f)
                lineTo(120f, 409f)
                close()
                moveTo(180f, 800f)
                quadTo(155.25f, 800f, 137.63f, 782.37f)
                quadTo(120f, 764.75f, 120f, 740f)
                lineTo(120f, 469f)
                lineTo(840f, 469f)
                lineTo(840f, 740f)
                quadTo(840f, 764.75f, 822.38f, 782.37f)
                quadTo(804.75f, 800f, 780f, 800f)
                lineTo(718f, 800f)
                quadTo(705.56f, 800f, 697.28f, 791f)
                quadTo(689f, 782f, 690f, 770f)
                quadTo(690f, 682f, 629.1f, 621f)
                quadTo(568.2f, 560f, 480f, 560f)
                quadTo(391.8f, 560f, 330.9f, 621.5f)
                quadTo(270f, 683f, 270f, 770f)
                quadTo(270f, 782f, 262.22f, 791f)
                quadTo(254.44f, 800f, 242f, 800f)
                lineTo(180f, 800f)
                close()
            }
        }.build()
        return _AddRowBelow!!
    }

@Suppress("ObjectPropertyName")
private var _AddRowBelow: ImageVector? = null
