package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChartPie: ImageVector
    get() {
        if (_ChartPie != null) {
            return _ChartPie!!
        }
        _ChartPie = ImageVector.Builder(
            name = "ChartPie",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 32f)
                verticalLineToRelative(96f)
                lineTo(44.86f, 176f)
                horizontalLineToRelative(0f)
                arcTo(96f, 96f, 0f, false, true, 128f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(71.87f, 53.27f)
                lineTo(136f, 114.14f)
                verticalLineTo(40.37f)
                arcTo(88f, 88f, 0f, false, true, 199.87f, 77.27f)
                close()
                moveTo(120f, 40.37f)
                verticalLineToRelative(83f)
                lineToRelative(-71.89f, 41.5f)
                arcTo(88f, 88f, 0f, false, true, 120f, 40.37f)
                close()
                moveTo(128f, 216f)
                arcToRelative(88f, 88f, 0f, false, true, -71.87f, -37.27f)
                lineTo(207.89f, 91.12f)
                arcTo(88f, 88f, 0f, false, true, 128f, 216f)
                close()
            }
        }.build()
        return _ChartPie!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPie: ImageVector? = null
