package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpen32: ImageVector
    get() {
        if (_BookOpen32 != null) {
            return _BookOpen32!!
        }
        _BookOpen32 = ImageVector.Builder(
            name = "BookOpen32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.25f, 4f)
                curveTo(3.01f, 4f, 2f, 5f, 2f, 6.25f)
                verticalLineToRelative(19.5f)
                curveTo(2f, 26.99f, 3f, 28f, 4.25f, 28f)
                horizontalLineToRelative(8f)
                curveToRelative(1.52f, 0f, 2.88f, -0.72f, 3.75f, -1.83f)
                arcTo(4.74f, 4.74f, 0f, false, false, 19.75f, 28f)
                horizontalLineToRelative(8f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(6.25f)
                curveTo(30f, 5.01f, 29f, 4f, 27.75f, 4f)
                horizontalLineToRelative(-8f)
                curveToRelative(-1.52f, 0f, -2.88f, 0.72f, -3.75f, 1.83f)
                arcTo(4.74f, 4.74f, 0f, false, false, 12.25f, 4f)
                horizontalLineToRelative(-8f)
                close()
                moveToRelative(0.25f, 21.5f)
                verticalLineToRelative(-19f)
                horizontalLineToRelative(7.75f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(13f, -16.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(7.75f)
                verticalLineToRelative(19f)
                horizontalLineToRelative(-7.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(8.75f)
                close()
            }
        }.build()
        return _BookOpen32!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen32: ImageVector? = null
