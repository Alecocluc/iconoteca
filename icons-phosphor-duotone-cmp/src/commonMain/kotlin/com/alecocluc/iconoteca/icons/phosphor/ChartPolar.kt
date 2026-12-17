package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ChartPolar: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 128f)
                arcToRelative(56f, 56f, 0f, true, true, -56f, -56f)
                arcTo(56f, 56f, 0f, false, true, 184f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(87.63f, 96f)
                horizontalLineTo(191.48f)
                arcTo(64.1f, 64.1f, 0f, false, false, 136f, 64.52f)
                verticalLineTo(40.37f)
                arcTo(88.13f, 88.13f, 0f, false, true, 215.63f, 120f)
                close()
                moveTo(120f, 120f)
                horizontalLineTo(80.68f)
                arcTo(48.09f, 48.09f, 0f, false, true, 120f, 80.68f)
                close()
                moveToRelative(0f, 16f)
                verticalLineToRelative(39.32f)
                arcTo(48.09f, 48.09f, 0f, false, true, 80.68f, 136f)
                close()
                moveToRelative(16f, 0f)
                horizontalLineToRelative(39.32f)
                arcTo(48.09f, 48.09f, 0f, false, true, 136f, 175.32f)
                close()
                moveToRelative(0f, -16f)
                verticalLineTo(80.68f)
                arcTo(48.09f, 48.09f, 0f, false, true, 175.32f, 120f)
                close()
                moveTo(120f, 40.37f)
                verticalLineTo(64.52f)
                arcTo(64.1f, 64.1f, 0f, false, false, 64.52f, 120f)
                horizontalLineTo(40.37f)
                arcTo(88.13f, 88.13f, 0f, false, true, 120f, 40.37f)
                close()
                moveTo(40.37f, 136f)
                horizontalLineTo(64.52f)
                arcTo(64.1f, 64.1f, 0f, false, false, 120f, 191.48f)
                verticalLineToRelative(24.15f)
                arcTo(88.13f, 88.13f, 0f, false, true, 40.37f, 136f)
                close()
                moveTo(136f, 215.63f)
                verticalLineTo(191.48f)
                arcTo(64.1f, 64.1f, 0f, false, false, 191.48f, 136f)
                horizontalLineToRelative(24.15f)
                arcTo(88.13f, 88.13f, 0f, false, true, 136f, 215.63f)
                close()
            }
        }.build()
        return _ChartPolar!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPolar: ImageVector? = null
