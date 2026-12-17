package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PointScan20: ImageVector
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
                moveTo(9f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.02f)
                arcTo(5f, 5f, 0f, false, false, 3.52f, 11f)
                horizontalLineTo(8f)
                verticalLineTo(6.52f)
                arcToRelative(5.07f, 5.07f, 0f, false, true, 1f, 0f)
                verticalLineTo(2.5f)
                close()
                moveTo(2.5f, 11f)
                horizontalLineToRelative(1.02f)
                arcToRelative(5.06f, 5.06f, 0f, false, false, 0f, 1f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                close()
                moveTo(8f, 17.5f)
                verticalLineToRelative(-1.02f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(1.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveToRelative(5.48f, -5.5f)
                horizontalLineToRelative(4.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4.02f)
                arcToRelative(5.07f, 5.07f, 0f, false, true, 0f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(4.48f)
                arcTo(5f, 5f, 0f, false, false, 13.48f, 12f)
                close()
                moveTo(8f, 16.48f)
                arcTo(5f, 5f, 0f, false, true, 3.52f, 12f)
                horizontalLineTo(8f)
                verticalLineToRelative(4.48f)
                close()
                moveTo(9f, 11f)
                horizontalLineToRelative(4.48f)
                arcTo(5f, 5f, 0f, false, false, 9f, 6.52f)
                verticalLineTo(11f)
                close()
            }
        }.build()
        return _PointScan20!!
    }

@Suppress("ObjectPropertyName")
private var _PointScan20: ImageVector? = null
