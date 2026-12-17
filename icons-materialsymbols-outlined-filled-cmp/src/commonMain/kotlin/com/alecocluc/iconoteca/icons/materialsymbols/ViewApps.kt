package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewApps: ImageVector
    get() {
        if (_ViewApps != null) {
            return _ViewApps!!
        }
        _ViewApps = ImageVector.Builder(
            name = "ViewApps",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40f, 800f)
                lineTo(40f, 160f)
                lineTo(271f, 198f)
                lineTo(271f, 762f)
                lineTo(40f, 800f)
                close()
                moveTo(361f, 761f)
                lineTo(361f, 200f)
                lineTo(599f, 200f)
                lineTo(599f, 761f)
                lineTo(361f, 761f)
                close()
                moveTo(920f, 800f)
                lineTo(689f, 762f)
                lineTo(689f, 198f)
                lineTo(920f, 160f)
                lineTo(920f, 800f)
                close()
                moveTo(100f, 729f)
                lineTo(211f, 710f)
                lineTo(211f, 249f)
                lineTo(100f, 231f)
                lineTo(100f, 729f)
                close()
                moveTo(421f, 701f)
                lineTo(539f, 701f)
                lineTo(539f, 260f)
                lineTo(421f, 260f)
                lineTo(421f, 701f)
                close()
                moveTo(860f, 729f)
                lineTo(860f, 231f)
                lineTo(749f, 249f)
                lineTo(749f, 711f)
                lineTo(860f, 729f)
                close()
                moveTo(100f, 729f)
                lineTo(100f, 231f)
                lineTo(211f, 249f)
                lineTo(211f, 710f)
                lineTo(100f, 729f)
                close()
                moveTo(421f, 701f)
                lineTo(421f, 260f)
                lineTo(539f, 260f)
                lineTo(539f, 701f)
                lineTo(421f, 701f)
                close()
                moveTo(860f, 729f)
                lineTo(749f, 711f)
                lineTo(749f, 249f)
                lineTo(860f, 231f)
                lineTo(860f, 729f)
                close()
            }
        }.build()
        return _ViewApps!!
    }

@Suppress("ObjectPropertyName")
private var _ViewApps: ImageVector? = null
