package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AppsAddIn16: ImageVector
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
                moveTo(13f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(12f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(4f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                verticalLineTo(1.5f)
                close()
                moveTo(3.75f, 2f)
                curveTo(2.78f, 2f, 2f, 2.78f, 2f, 3.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(8.5f)
                verticalLineTo(3.75f)
                curveTo(8.5f, 2.78f, 7.72f, 2f, 6.75f, 2f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(7.5f, 8.5f)
                verticalLineTo(13f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(4.5f)
                close()
                moveToRelative(0f, -4.75f)
                verticalLineTo(7.5f)
                horizontalLineTo(3f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(3f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
                moveTo(12.25f, 13f)
                horizontalLineTo(8.5f)
                verticalLineTo(8.5f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                close()
            }
        }.build()
        return _AppsAddIn16!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddIn16: ImageVector? = null
