package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpen28: ImageVector
    get() {
        if (_BookOpen28 != null) {
            return _BookOpen28!!
        }
        _BookOpen28 = ImageVector.Builder(
            name = "BookOpen28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 4f)
                curveToRelative(0.98f, 0f, 1.86f, 0.4f, 2.5f, 1.05f)
                arcTo(3.49f, 3.49f, 0f, false, true, 16.5f, 4f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.98f, 0f, -1.86f, -0.4f, -2.5f, -1.05f)
                arcTo(3.49f, 3.49f, 0f, false, true, 11.5f, 24f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(13f, 20.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                close()
                moveToRelative(2f, -13f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(24f)
                verticalLineTo(6f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                close()
            }
        }.build()
        return _BookOpen28!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen28: ImageVector? = null
