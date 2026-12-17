package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpen20: ImageVector
    get() {
        if (_BookOpen20 != null) {
            return _BookOpen20!!
        }
        _BookOpen20 = ImageVector.Builder(
            name = "BookOpen20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 16.14f)
                curveToRelative(-0.5f, 0.53f, -1.21f, 0.86f, -2f, 0.86f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 17f, 2f, 16.22f, 2f, 15.25f)
                verticalLineTo(4.75f)
                curveTo(2f, 3.78f, 2.78f, 3f, 3.75f, 3f)
                horizontalLineTo(8f)
                curveToRelative(0.79f, 0f, 1.5f, 0.33f, 2f, 0.86f)
                curveToRelative(0.5f, -0.53f, 1.21f, -0.86f, 2f, -0.86f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(12f)
                curveToRelative(-0.79f, 0f, -1.5f, -0.33f, -2f, -0.86f)
                close()
                moveTo(3.5f, 4.75f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineTo(8f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-8.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(3.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                close()
                moveToRelative(7.25f, 9.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineTo(4.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(12f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(8.5f)
                close()
            }
        }.build()
        return _BookOpen20!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen20: ImageVector? = null
