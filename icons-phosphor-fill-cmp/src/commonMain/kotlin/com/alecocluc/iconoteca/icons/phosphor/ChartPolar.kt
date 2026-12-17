package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ChartPolar: ImageVector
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
                moveTo(120f, 199.54f)
                verticalLineToRelative(27.74f)
                arcToRelative(4f, 4f, 0f, false, true, -4.46f, 4f)
                arcToRelative(104.22f, 104.22f, 0f, false, true, -90.8f, -90.8f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4.46f)
                horizontalLineTo(56.46f)
                arcTo(72.11f, 72.11f, 0f, false, false, 120f, 199.54f)
                close()
                moveTo(183.42f, 136f)
                horizontalLineTo(136f)
                verticalLineToRelative(47.42f)
                arcTo(56.11f, 56.11f, 0f, false, false, 183.42f, 136f)
                close()
                moveTo(136f, 72.58f)
                verticalLineTo(120f)
                horizontalLineToRelative(47.42f)
                arcTo(56.11f, 56.11f, 0f, false, false, 136f, 72.58f)
                close()
                moveTo(227.28f, 136f)
                horizontalLineTo(199.54f)
                arcTo(72.11f, 72.11f, 0f, false, true, 136f, 199.54f)
                verticalLineToRelative(27.74f)
                arcToRelative(4f, 4f, 0f, false, false, 4.46f, 4f)
                arcToRelative(104.22f, 104.22f, 0f, false, false, 90.8f, -90.8f)
                arcTo(4f, 4f, 0f, false, false, 227.28f, 136f)
                close()
                moveToRelative(-27.74f, -16f)
                horizontalLineToRelative(27.74f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4.46f)
                arcToRelative(104.22f, 104.22f, 0f, false, false, -90.8f, -90.8f)
                arcToRelative(4f, 4f, 0f, false, false, -4.46f, 4f)
                verticalLineTo(56.46f)
                arcTo(72.11f, 72.11f, 0f, false, true, 199.54f, 120f)
                close()
                moveToRelative(-84f, -95.26f)
                arcToRelative(104.22f, 104.22f, 0f, false, false, -90.8f, 90.8f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4.46f)
                horizontalLineTo(56.46f)
                arcTo(72.11f, 72.11f, 0f, false, true, 120f, 56.46f)
                verticalLineTo(28.72f)
                arcTo(4f, 4f, 0f, false, false, 115.54f, 24.74f)
                close()
                moveTo(72.58f, 120f)
                horizontalLineTo(120f)
                verticalLineTo(72.58f)
                arcTo(56.11f, 56.11f, 0f, false, false, 72.58f, 120f)
                close()
                moveTo(120f, 183.42f)
                verticalLineTo(136f)
                horizontalLineTo(72.58f)
                arcTo(56.11f, 56.11f, 0f, false, false, 120f, 183.42f)
                close()
            }
        }.build()
        return _ChartPolar!!
    }

@Suppress("ObjectPropertyName")
private var _ChartPolar: ImageVector? = null
