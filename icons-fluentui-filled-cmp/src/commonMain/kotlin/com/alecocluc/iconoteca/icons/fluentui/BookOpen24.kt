package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpen24: ImageVector
    get() {
        if (_BookOpen24 != null) {
            return _BookOpen24!!
        }
        _BookOpen24 = ImageVector.Builder(
            name = "BookOpen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                curveToRelative(0.77f, 0f, 1.47f, -0.29f, 2f, -0.76f)
                curveToRelative(0.53f, 0.47f, 1.23f, 0.76f, 2f, 0.76f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.77f, 0f, -1.47f, 0.29f, -2f, 0.76f)
                arcTo(2.99f, 2.99f, 0f, false, false, 10f, 4f)
                horizontalLineTo(4f)
                close()
                moveToRelative(7f, 3f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(2f, 10f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _BookOpen24!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen24: ImageVector? = null
