package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookOpen28: ImageVector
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
                curveToRelative(1f, 0f, 1.9f, 0.46f, 2.5f, 1.17f)
                curveToRelative(0.6f, -0.71f, 1.5f, -1.17f, 2.5f, -1.17f)
                horizontalLineToRelative(7.75f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(16.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(16.5f)
                curveToRelative(-1f, 0f, -1.9f, -0.46f, -2.5f, -1.17f)
                curveToRelative(-0.6f, 0.71f, -1.5f, 1.17f, -2.5f, 1.17f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 24f, 2f, 23.22f, 2f, 22.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.78f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineToRelative(7.75f)
                close()
                moveToRelative(1.75f, 16.75f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(3.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(16.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(7.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                close()
                moveToRelative(1.5f, -13.5f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(7.75f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineTo(5.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(16.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                close()
            }
        }.build()
        return _BookOpen28!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen28: ImageVector? = null
