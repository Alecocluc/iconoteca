package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Widgets: ImageVector
    get() {
        if (_Widgets != null) {
            return _Widgets!!
        }
        _Widgets = ImageVector.Builder(
            name = "Widgets",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(679f, 494f)
                lineTo(466f, 281f)
                lineTo(679f, 68f)
                lineTo(892f, 281f)
                lineTo(679f, 494f)
                close()
                moveTo(120f, 422f)
                lineTo(120f, 121f)
                lineTo(421f, 121f)
                lineTo(421f, 422f)
                lineTo(120f, 422f)
                close()
                moveTo(538f, 840f)
                lineTo(538f, 539f)
                lineTo(839f, 539f)
                lineTo(839f, 840f)
                lineTo(538f, 840f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 539f)
                lineTo(421f, 539f)
                lineTo(421f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 362f)
                lineTo(361f, 362f)
                lineTo(361f, 181f)
                lineTo(180f, 181f)
                lineTo(180f, 362f)
                close()
                moveTo(682f, 413f)
                lineTo(811f, 284f)
                lineTo(682f, 155f)
                lineTo(553f, 284f)
                lineTo(682f, 413f)
                close()
                moveTo(598f, 780f)
                lineTo(779f, 780f)
                lineTo(779f, 599f)
                lineTo(598f, 599f)
                lineTo(598f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(361f, 780f)
                lineTo(361f, 599f)
                lineTo(180f, 599f)
                lineTo(180f, 780f)
                close()
                moveTo(361f, 362f)
                close()
                moveTo(553f, 284f)
                close()
                moveTo(361f, 599f)
                close()
                moveTo(598f, 599f)
                close()
            }
        }.build()
        return _Widgets!!
    }

@Suppress("ObjectPropertyName")
private var _Widgets: ImageVector? = null
