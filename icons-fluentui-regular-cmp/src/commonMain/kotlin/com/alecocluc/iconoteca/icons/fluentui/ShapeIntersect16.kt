package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShapeIntersect16: ImageVector
    get() {
        if (_ShapeIntersect16 != null) {
            return _ShapeIntersect16!!
        }
        _ShapeIntersect16 = ImageVector.Builder(
            name = "ShapeIntersect16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                close()
                moveToRelative(8f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(1f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(3f)
                verticalLineTo(4f)
                close()
                moveTo(6f, 9.7f)
                verticalLineToRelative(0.3f)
                horizontalLineToRelative(1.3f)
                lineTo(10f, 7.3f)
                verticalLineTo(6f)
                horizontalLineToRelative(-0.3f)
                lineTo(6f, 9.7f)
                close()
                moveTo(8.3f, 6f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.3f)
                lineTo(8.3f, 6f)
                close()
                moveTo(11f, 9f)
                arcToRelative(2.01f, 2.01f, 0f, false, true, -1.68f, 1.97f)
                curveTo(9.22f, 11f, 9.1f, 11f, 9f, 11f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-2.3f, 1f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.3f)
                lineTo(8.7f, 10f)
                close()
            }
        }.build()
        return _ShapeIntersect16!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeIntersect16: ImageVector? = null
