package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ChartPolar: ImageVector
    get() {
        if (_ChartPolar != null) {
            return _ChartPolar!!
        }
        _ChartPolar = ImageVector.Builder(
            name = "ChartPolar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(83.13f, 96f)
                horizontalLineTo(194.92f)
                arcTo(68.16f, 68.16f, 0f, false, false, 140f, 61.08f)
                verticalLineTo(44.87f)
                arcTo(84.18f, 84.18f, 0f, false, true, 211.13f, 116f)
                close()
                moveTo(116f, 116f)
                horizontalLineTo(85.68f)
                arcTo(44.13f, 44.13f, 0f, false, true, 116f, 85.68f)
                close()
                moveToRelative(0f, 24f)
                verticalLineToRelative(30.32f)
                arcTo(44.13f, 44.13f, 0f, false, true, 85.68f, 140f)
                close()
                moveToRelative(24f, 0f)
                horizontalLineToRelative(30.32f)
                arcTo(44.13f, 44.13f, 0f, false, true, 140f, 170.32f)
                close()
                moveToRelative(0f, -24f)
                verticalLineTo(85.68f)
                arcTo(44.13f, 44.13f, 0f, false, true, 170.32f, 116f)
                close()
                moveTo(116f, 44.87f)
                verticalLineTo(61.08f)
                arcTo(68.16f, 68.16f, 0f, false, false, 61.08f, 116f)
                horizontalLineTo(44.87f)
                arcTo(84.18f, 84.18f, 0f, false, true, 116f, 44.87f)
                close()
                moveTo(44.87f, 140f)
                horizontalLineTo(61.08f)
                arcTo(68.16f, 68.16f, 0f, false, false, 116f, 194.92f)
                verticalLineToRelative(16.21f)
                arcTo(84.18f, 84.18f, 0f, false, true, 44.87f, 140f)
                close()
                moveTo(140f, 211.13f)
                verticalLineTo(194.92f)
                arcTo(68.16f, 68.16f, 0f, false, false, 194.92f, 140f)
                horizontalLineToRelative(16.21f)
                arcTo(84.18f, 84.18f, 0f, false, true, 140f, 211.13f)
                close()
            }
        }.build()
        return _ChartPolar!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPolar: ImageVector? = null
