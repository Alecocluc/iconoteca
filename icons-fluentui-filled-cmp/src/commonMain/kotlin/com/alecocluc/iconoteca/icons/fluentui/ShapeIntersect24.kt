package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShapeIntersect24: ImageVector
    get() {
        if (_ShapeIntersect24 != null) {
            return _ShapeIntersect24!!
        }
        _ShapeIntersect24 = ImageVector.Builder(
            name = "ShapeIntersect24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.25f)
                curveTo(2f, 3.45f, 3.46f, 2f, 5.25f, 2f)
                horizontalLineToRelative(8f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(2.25f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-8f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.25f, -3.25f)
                verticalLineTo(16.5f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(13f, 0f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(-4.25f)
                arcToRelative(3.23f, 3.23f, 0f, false, true, 3.25f, -3.25f)
                horizontalLineTo(15f)
                verticalLineTo(5.25f)
                close()
                moveToRelative(1f, 9.73f)
                arcTo(3.38f, 3.38f, 0f, false, true, 14.98f, 16f)
                curveToRelative(-0.5f, 0.32f, -1.1f, 0.5f, -1.73f, 0.5f)
                horizontalLineTo(9f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(16.5f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.64f, -0.18f, 1.23f, -0.5f, 1.73f)
                close()
            }
        }.build()
        return _ShapeIntersect24!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeIntersect24: ImageVector? = null
