package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Healing: ImageVector
    get() {
        if (_Healing != null) {
            return _Healing!!
        }
        _Healing = ImageVector.Builder(
            name = "Healing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 905f)
                lineTo(55f, 700f)
                lineTo(705f, 50f)
                lineTo(910f, 255f)
                lineTo(260f, 905f)
                close()
                moveTo(504f, 704f)
                lineTo(709f, 499f)
                lineTo(910f, 700f)
                lineTo(705f, 905f)
                lineTo(504f, 704f)
                close()
                moveTo(511f, 579f)
                quadTo(522f, 568f, 522f, 551f)
                quadTo(522f, 534f, 511f, 523f)
                quadTo(500f, 512f, 483f, 512f)
                quadTo(466f, 512f, 455f, 523f)
                quadTo(444f, 534f, 444f, 551f)
                quadTo(444f, 568f, 455f, 579f)
                quadTo(466f, 590f, 483f, 590f)
                quadTo(500f, 590f, 511f, 579f)
                close()
                moveTo(409f, 516f)
                quadTo(426f, 516f, 437f, 505f)
                quadTo(448f, 494f, 448f, 477f)
                quadTo(448f, 460f, 437f, 449f)
                quadTo(426f, 438f, 409f, 438f)
                quadTo(392f, 438f, 381f, 449f)
                quadTo(370f, 460f, 370f, 477f)
                quadTo(370f, 494f, 381f, 505f)
                quadTo(392f, 516f, 409f, 516f)
                close()
                moveTo(556f, 516f)
                quadTo(573f, 516f, 584f, 505f)
                quadTo(595f, 494f, 595f, 477f)
                quadTo(595f, 460f, 584f, 449f)
                quadTo(573f, 438f, 556f, 438f)
                quadTo(539f, 438f, 528f, 449f)
                quadTo(517f, 460f, 517f, 477f)
                quadTo(517f, 494f, 528f, 505f)
                quadTo(539f, 516f, 556f, 516f)
                close()
                moveTo(257f, 458f)
                lineTo(55f, 255f)
                lineTo(260f, 50f)
                lineTo(461f, 251f)
                lineTo(257f, 458f)
                close()
                moveTo(511f, 432f)
                quadTo(522f, 421f, 522f, 404f)
                quadTo(522f, 387f, 511f, 376f)
                quadTo(500f, 365f, 483f, 365f)
                quadTo(466f, 365f, 455f, 376f)
                quadTo(444f, 387f, 444f, 404f)
                quadTo(444f, 421f, 455f, 432f)
                quadTo(466f, 443f, 483f, 443f)
                quadTo(500f, 443f, 511f, 432f)
                close()
            }
        }.build()
        return _Healing!!
    }

@Suppress("ObjectPropertyName")
private var _Healing: ImageVector? = null
