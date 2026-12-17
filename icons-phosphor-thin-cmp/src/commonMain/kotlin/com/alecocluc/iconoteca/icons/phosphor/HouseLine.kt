package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HouseLine: ImageVector
    get() {
        if (_HouseLine != null) {
            return _HouseLine!!
        }
        _HouseLine = ImageVector.Builder(
            name = "HouseLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 212f)
                horizontalLineTo(220f)
                verticalLineTo(115.54f)
                arcToRelative(12f, 12f, 0f, false, false, -3.87f, -8.82f)
                lineTo(136.07f, 31.13f)
                arcToRelative(12f, 12f, 0f, false, false, -16.2f, 0.05f)
                lineTo(39.93f, 106.67f)
                arcTo(12f, 12f, 0f, false, false, 36f, 115.54f)
                verticalLineTo(212f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(240f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(44f, 115.54f)
                arcToRelative(4.09f, 4.09f, 0f, false, true, 1.36f, -3f)
                lineTo(125.3f, 37.05f)
                arcToRelative(4f, 4f, 0f, false, true, 5.33f, 0f)
                lineToRelative(80.06f, 75.58f)
                arcToRelative(4f, 4f, 0f, false, true, 1.31f, 3f)
                verticalLineTo(212f)
                horizontalLineTo(156f)
                verticalLineTo(160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(52f)
                horizontalLineTo(44f)
                close()
                moveTo(148f, 212f)
                horizontalLineTo(108f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _HouseLine!!
    }

@Suppress("ObjectPropertyName")
private var _HouseLine: ImageVector? = null
