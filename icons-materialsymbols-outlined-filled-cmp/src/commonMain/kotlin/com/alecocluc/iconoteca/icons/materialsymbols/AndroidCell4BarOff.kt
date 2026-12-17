package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AndroidCell4BarOff: ImageVector
    get() {
        if (_AndroidCell4BarOff != null) {
            return _AndroidCell4BarOff!!
        }
        _AndroidCell4BarOff = ImageVector.Builder(
            name = "AndroidCell4BarOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(823f, 828f)
                lineTo(653f, 710f)
                lineTo(653f, 800f)
                lineTo(553f, 800f)
                lineTo(553f, 640f)
                lineTo(407f, 537f)
                lineTo(407f, 800f)
                lineTo(307f, 800f)
                lineTo(307f, 467f)
                lineTo(36f, 278f)
                lineTo(82f, 213f)
                lineTo(868f, 763f)
                lineTo(823f, 828f)
                close()
                moveTo(900f, 712f)
                lineTo(800f, 642f)
                lineTo(800f, 161f)
                lineTo(900f, 161f)
                lineTo(900f, 712f)
                close()
                moveTo(60f, 800f)
                lineTo(60f, 492f)
                lineTo(160f, 492f)
                lineTo(160f, 800f)
                lineTo(60f, 800f)
                close()
                moveTo(653f, 539f)
                lineTo(553f, 469f)
                lineTo(553f, 285f)
                lineTo(653f, 285f)
                lineTo(653f, 539f)
                close()
            }
        }.build()
        return _AndroidCell4BarOff!!
    }

@Suppress("ObjectPropertyName")
private var _AndroidCell4BarOff: ImageVector? = null
