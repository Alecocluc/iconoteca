package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpen16: ImageVector
    get() {
        if (_BookOpen16 != null) {
            return _BookOpen16!!
        }
        _BookOpen16 = ImageVector.Builder(
            name = "BookOpen16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 2f)
                curveTo(1.78f, 2f, 1f, 2.78f, 1f, 3.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(6f)
                curveToRelative(0.79f, 0f, 1.5f, -0.33f, 2f, -0.86f)
                curveToRelative(0.5f, 0.53f, 1.21f, 0.86f, 2f, 0.86f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-8.5f)
                curveTo(15f, 2.78f, 14.22f, 2f, 13.25f, 2f)
                horizontalLineTo(10f)
                curveToRelative(-0.79f, 0f, -1.5f, 0.33f, -2f, 0.86f)
                arcTo(2.74f, 2.74f, 0f, false, false, 6f, 2f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(4.5f, 2.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(2.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineTo(6f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
                moveToRelative(1.5f, 6.5f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineTo(10f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _BookOpen16!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen16: ImageVector? = null
