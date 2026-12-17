package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RectangleLandscapeSync16: ImageVector
    get() {
        if (_RectangleLandscapeSync16 != null) {
            return _RectangleLandscapeSync16!!
        }
        _RectangleLandscapeSync16 = ImageVector.Builder(
            name = "RectangleLandscapeSync16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(1.84f)
                curveToRelative(-0.28f, -0.4f, -0.62f, -0.77f, -1f, -1.08f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                curveTo(2.67f, 4f, 2f, 4.67f, 2f, 5.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(6.5f, -3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.47f)
                arcToRelative(1.98f, 1.98f, 0f, false, false, -1.72f, -0.1f)
                arcToRelative(2f, 2f, 0f, false, false, -0.66f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.71f)
                arcTo(3f, 3f, 0f, false, true, 12f, 8.15f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-0.88f, 5.53f)
                arcTo(3f, 3f, 0f, false, true, 9f, 12.85f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.47f)
                arcToRelative(1.99f, 1.99f, 0f, false, false, 2.38f, -0.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.71f, 0.71f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.66f)
                close()
            }
        }.build()
        return _RectangleLandscapeSync16!!
    }

@Suppress("ObjectPropertyName")
private var _RectangleLandscapeSync16: ImageVector? = null
