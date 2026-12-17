package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PointScan20: ImageVector
    get() {
        if (_PointScan20 != null) {
            return _PointScan20!!
        }
        _PointScan20 = ImageVector.Builder(
            name = "PointScan20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4.02f)
                arcTo(5f, 5f, 0f, false, true, 13.48f, 11f)
                horizontalLineToRelative(4.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-4.02f)
                arcTo(5f, 5f, 0f, false, true, 9f, 16.48f)
                verticalLineToRelative(1.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.02f)
                arcTo(5f, 5f, 0f, false, true, 3.52f, 12f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(1.02f)
                arcTo(5f, 5f, 0f, false, true, 8f, 6.52f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(4.53f, 12f)
                arcTo(4f, 4f, 0f, false, false, 8f, 15.47f)
                verticalLineTo(12f)
                horizontalLineTo(4.53f)
                close()
                moveTo(8f, 11f)
                verticalLineTo(7.53f)
                arcTo(4f, 4f, 0f, false, false, 4.53f, 11f)
                horizontalLineTo(8f)
                close()
                moveToRelative(1f, 1f)
                verticalLineToRelative(3.47f)
                arcTo(4f, 4f, 0f, false, false, 12.47f, 12f)
                horizontalLineTo(9f)
                close()
                moveToRelative(3.47f, -1f)
                arcTo(4f, 4f, 0f, false, false, 9f, 7.53f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.47f)
                close()
            }
        }.build()
        return _PointScan20!!
    }

@Suppress("ObjectPropertyName")
private var _PointScan20: ImageVector? = null
