package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AppsAddIn16: ImageVector
    get() {
        if (_AppsAddIn16 != null) {
            return _AppsAddIn16!!
        }
        _AppsAddIn16 = ImageVector.Builder(
            name = "AppsAddIn16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 1f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(13f)
                verticalLineToRelative(1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(-1.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.25f)
                verticalLineTo(1.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(-8.5f, 2.5f)
                horizontalLineTo(7f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                close()
                moveToRelative(5f, 3.75f)
                verticalLineToRelative(-3.5f)
                curveTo(8.75f, 2.78f, 7.97f, 2f, 7f, 2f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 2f, 2f, 2.78f, 2f, 3.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(9f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(-1.5f, 1.5f)
                verticalLineToRelative(3.75f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(3.75f)
                close()
                moveToRelative(1.5f, 3.75f)
                verticalLineTo(8.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _AppsAddIn16!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddIn16: ImageVector? = null
