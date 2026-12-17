package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DoorSliding: ImageVector
    get() {
        if (_DoorSliding != null) {
            return _DoorSliding!!
        }
        _DoorSliding = ImageVector.Builder(
            name = "DoorSliding",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(344.5f, 500.5f)
                quadTo(334f, 490f, 334f, 476f)
                quadTo(334f, 462f, 344.5f, 451.5f)
                quadTo(355f, 441f, 369f, 441f)
                quadTo(383f, 441f, 393.5f, 451.5f)
                quadTo(404f, 462f, 404f, 476f)
                quadTo(404f, 490f, 393.5f, 500.5f)
                quadTo(383f, 511f, 369f, 511f)
                quadTo(355f, 511f, 344.5f, 500.5f)
                close()
                moveTo(567.5f, 500.5f)
                quadTo(557f, 490f, 557f, 476f)
                quadTo(557f, 462f, 567.5f, 451.5f)
                quadTo(578f, 441f, 592f, 441f)
                quadTo(606f, 441f, 616.5f, 451.5f)
                quadTo(627f, 462f, 627f, 476f)
                quadTo(627f, 490f, 616.5f, 500.5f)
                quadTo(606f, 511f, 592f, 511f)
                quadTo(578f, 511f, 567.5f, 500.5f)
                close()
                moveTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.37f)
                quadTo(120f, 822.75f, 120f, 810f)
                quadTo(120f, 797f, 128.5f, 788.5f)
                quadTo(137f, 780f, 150f, 780f)
                lineTo(166f, 780f)
                lineTo(166f, 180f)
                quadTo(166f, 156f, 184f, 138f)
                quadTo(202f, 120f, 226f, 120f)
                lineTo(734f, 120f)
                quadTo(758f, 120f, 776f, 138f)
                quadTo(794f, 156f, 794f, 180f)
                lineTo(794f, 780f)
                lineTo(810f, 780f)
                quadTo(822.75f, 780f, 831.38f, 788.68f)
                quadTo(840f, 797.35f, 840f, 810.18f)
                quadTo(840f, 823f, 831.38f, 831.5f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(150f, 840f)
                close()
                moveTo(226f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 180f)
                lineTo(226f, 180f)
                lineTo(226f, 780f)
                close()
                moveTo(510f, 780f)
                lineTo(734f, 780f)
                lineTo(734f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 780f)
                close()
                moveTo(480f, 448f)
                close()
            }
        }.build()
        return _DoorSliding!!
    }

@Suppress("ObjectPropertyName")
private var _DoorSliding: ImageVector? = null
