package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChartPolar: ImageVector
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
                moveTo(128f, 28f)
                arcTo(100f, 100f, 0f, true, false, 228f, 128f)
                arcTo(100.11f, 100.11f, 0f, false, false, 128f, 28f)
                close()
                moveToRelative(91.91f, 96f)
                horizontalLineTo(187.85f)
                arcTo(60.07f, 60.07f, 0f, false, false, 132f, 68.15f)
                verticalLineTo(36.09f)
                arcTo(92.13f, 92.13f, 0f, false, true, 219.91f, 124f)
                close()
                moveTo(124f, 124f)
                horizontalLineTo(76.17f)
                arcTo(52.05f, 52.05f, 0f, false, true, 124f, 76.17f)
                close()
                moveToRelative(0f, 8f)
                verticalLineToRelative(47.83f)
                arcTo(52.05f, 52.05f, 0f, false, true, 76.17f, 132f)
                close()
                moveToRelative(8f, 0f)
                horizontalLineToRelative(47.83f)
                arcTo(52.05f, 52.05f, 0f, false, true, 132f, 179.83f)
                close()
                moveToRelative(0f, -8f)
                verticalLineTo(76.17f)
                arcTo(52.05f, 52.05f, 0f, false, true, 179.83f, 124f)
                close()
                moveToRelative(-8f, -87.91f)
                verticalLineTo(68.15f)
                arcTo(60.07f, 60.07f, 0f, false, false, 68.15f, 124f)
                horizontalLineTo(36.09f)
                arcTo(92.13f, 92.13f, 0f, false, true, 124f, 36.09f)
                close()
                moveTo(36.09f, 132f)
                horizontalLineTo(68.15f)
                arcTo(60.07f, 60.07f, 0f, false, false, 124f, 187.85f)
                verticalLineToRelative(32.06f)
                arcTo(92.13f, 92.13f, 0f, false, true, 36.09f, 132f)
                close()
                moveTo(132f, 219.91f)
                verticalLineTo(187.85f)
                arcTo(60.07f, 60.07f, 0f, false, false, 187.85f, 132f)
                horizontalLineToRelative(32.06f)
                arcTo(92.13f, 92.13f, 0f, false, true, 132f, 219.91f)
                close()
            }
        }.build()
        return _ChartPolar!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPolar: ImageVector? = null
