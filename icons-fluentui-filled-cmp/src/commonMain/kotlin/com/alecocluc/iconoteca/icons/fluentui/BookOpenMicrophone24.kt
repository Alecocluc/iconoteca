package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpenMicrophone24: ImageVector
    get() {
        if (_BookOpenMicrophone24 != null) {
            return _BookOpenMicrophone24!!
        }
        _BookOpenMicrophone24 = ImageVector.Builder(
            name = "BookOpenMicrophone24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.25f, 16f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4f, 4.69f)
                verticalLineToRelative(0.81f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.81f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4f, -4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 6.5f, 0f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveTo(10f, 4f)
                curveToRelative(0.77f, 0f, 1.47f, 0.29f, 2f, 0.76f)
                arcTo(2.99f, 2.99f, 0f, false, true, 14f, 4f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(9.02f)
                curveToRelative(-0.18f, 0.03f, -0.34f, 0.08f, -0.5f, 0.15f)
                verticalLineToRelative(-0.92f)
                curveToRelative(0f, -1.15f, -0.6f, -2.16f, -1.5f, -2.74f)
                verticalLineTo(6f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(8.53f)
                curveToRelative(-0.3f, 0.31f, -0.5f, 0.74f, -0.5f, 1.22f)
                curveToRelative(0f, 1.19f, 0.36f, 2.29f, 0.97f, 3.2f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -1.47f, -0.71f)
                curveToRelative(-0.53f, 0.47f, -1.23f, 0.76f, -2f, 0.76f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(8.25f, 8f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(2.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                close()
                moveTo(4f, 18f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _BookOpenMicrophone24!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenMicrophone24: ImageVector? = null
