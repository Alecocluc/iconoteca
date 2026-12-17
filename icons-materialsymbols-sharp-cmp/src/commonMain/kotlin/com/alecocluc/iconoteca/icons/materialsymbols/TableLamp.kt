package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TableLamp: ImageVector
    get() {
        if (_TableLamp != null) {
            return _TableLamp!!
        }
        _TableLamp = ImageVector.Builder(
            name = "TableLamp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 840f)
                lineTo(520f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(520f, 840f)
                close()
                moveTo(191f, 380f)
                lineTo(380f, 380f)
                lineTo(380f, 180f)
                lineTo(278f, 180f)
                lineTo(191f, 380f)
                close()
                moveTo(650f, 740f)
                lineTo(650f, 270f)
                lineTo(440f, 270f)
                lineTo(440f, 440f)
                lineTo(99f, 440f)
                lineTo(239f, 120f)
                lineTo(440f, 120f)
                lineTo(440f, 210f)
                lineTo(710f, 210f)
                lineTo(710f, 740f)
                lineTo(650f, 740f)
                close()
                moveTo(191f, 380f)
                lineTo(380f, 380f)
                lineTo(191f, 380f)
                close()
            }
        }.build()
        return _TableLamp!!
    }

@Suppress("ObjectPropertyName")
private var _TableLamp: ImageVector? = null
