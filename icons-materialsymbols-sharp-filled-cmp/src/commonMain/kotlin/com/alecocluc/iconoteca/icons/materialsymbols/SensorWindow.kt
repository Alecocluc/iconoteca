package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SensorWindow: ImageVector
    get() {
        if (_SensorWindow != null) {
            return _SensorWindow!!
        }
        _SensorWindow = ImageVector.Builder(
            name = "SensorWindow",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 880f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
                moveTo(250f, 450f)
                lineTo(410f, 450f)
                lineTo(410f, 410f)
                lineTo(550f, 410f)
                lineTo(550f, 450f)
                lineTo(710f, 450f)
                lineTo(710f, 170f)
                lineTo(250f, 170f)
                lineTo(250f, 450f)
                close()
                moveTo(250f, 510f)
                lineTo(250f, 790f)
                lineTo(710f, 790f)
                lineTo(710f, 510f)
                lineTo(250f, 510f)
                close()
                moveTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                close()
            }
        }.build()
        return _SensorWindow!!
    }

@Suppress("ObjectPropertyName")
private var _SensorWindow: ImageVector? = null
