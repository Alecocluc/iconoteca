package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ListBar20: ImageVector
    get() {
        if (_ListBar20 != null) {
            return _ListBar20!!
        }
        _ListBar20 = ImageVector.Builder(
            name = "ListBar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 17f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                close()
                moveTo(7f, 8f)
                verticalLineToRelative(4f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 10.5f)
                verticalLineToRelative(-1f)
                curveTo(3f, 8.67f, 3.67f, 8f, 4.5f, 8f)
                horizontalLineTo(7f)
                close()
                moveToRelative(1f, -1f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(4f)
                close()
                moveTo(7f, 3f)
                verticalLineToRelative(4f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 5.5f)
                verticalLineToRelative(-1f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineTo(7f)
                close()
                moveToRelative(0f, 10f)
                verticalLineToRelative(4f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineToRelative(-1f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(7f)
                close()
            }
        }.build()
        return _ListBar20!!
    }

@Suppress("ObjectPropertyName")
private var _ListBar20: ImageVector? = null
