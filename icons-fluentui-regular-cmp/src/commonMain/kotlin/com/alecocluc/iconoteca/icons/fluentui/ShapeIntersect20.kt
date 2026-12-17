package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShapeIntersect20: ImageVector
    get() {
        if (_ShapeIntersect20 != null) {
            return _ShapeIntersect20!!
        }
        _ShapeIntersect20 = ImageVector.Builder(
            name = "ShapeIntersect20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 4.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(2.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 9.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7f, 15.5f)
                verticalLineTo(13f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 10.5f)
                verticalLineToRelative(-6f)
                close()
                moveToRelative(10f, 0f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-6f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(7f)
                verticalLineTo(9.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 9.5f, 7f)
                horizontalLineTo(12f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(-4f, 6.2f)
                verticalLineTo(12f)
                horizontalLineToRelative(0.3f)
                lineTo(12f, 8.3f)
                verticalLineTo(8f)
                horizontalLineToRelative(-1.3f)
                lineTo(8f, 10.7f)
                close()
                moveToRelative(0.02f, -1.42f)
                lineToRelative(1.26f, -1.26f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.26f, 1.26f)
                close()
                moveTo(13f, 8f)
                verticalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(13f)
                close()
                moveToRelative(-3.3f, 4f)
                horizontalLineToRelative(0.8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-0.8f)
                lineTo(9.7f, 12f)
                close()
            }
        }.build()
        return _ShapeIntersect20!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeIntersect20: ImageVector? = null
