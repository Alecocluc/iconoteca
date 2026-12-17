package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Trophy16: ImageVector
    get() {
        if (_Trophy16 != null) {
            return _Trophy16!!
        }
        _Trophy16 = ImageVector.Builder(
            name = "Trophy16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.12f, 2.47f)
                arcToRelative(4f, 4f, 0f, false, true, -3.38f, 3f)
                verticalLineTo(12f)
                horizontalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(14f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.03f)
                arcToRelative(4f, 4f, 0f, false, true, -3.38f, -3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 5.5f)
                verticalLineToRelative(-1f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineTo(4f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0.07f)
                verticalLineTo(3f)
                close()
                moveToRelative(1f, 3.91f)
                curveToRelative(0.58f, -0.2f, 1f, -0.76f, 1f, -1.41f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(2.91f)
                close()
                moveTo(4f, 4f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.65f, 0.42f, 1.2f, 1f, 1.41f)
                verticalLineTo(4f)
                close()
                moveToRelative(1f, 10f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _Trophy16!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy16: ImageVector? = null
