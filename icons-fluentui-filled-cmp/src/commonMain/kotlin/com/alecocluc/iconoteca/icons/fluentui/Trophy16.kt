package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Trophy16: ImageVector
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
                horizontalLineToRelative(-0.5f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.12f, 2.47f)
                arcToRelative(4f, 4f, 0f, false, false, 3.38f, 3f)
                verticalLineTo(12f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-1.03f)
                arcToRelative(4f, 4f, 0f, false, false, 3.38f, -3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14f, 5.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(8f, 1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 0.65f, -0.42f, 1.2f, -1f, 1.41f)
                verticalLineTo(4f)
                close()
                moveTo(4f, 4f)
                verticalLineToRelative(2.91f)
                curveToRelative(-0.58f, -0.2f, -1f, -0.76f, -1f, -1.41f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineTo(4f)
                close()
            }
        }.build()
        return _Trophy16!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy16: ImageVector? = null
