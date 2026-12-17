package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SensorWindow: ImageVector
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
                moveTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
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
