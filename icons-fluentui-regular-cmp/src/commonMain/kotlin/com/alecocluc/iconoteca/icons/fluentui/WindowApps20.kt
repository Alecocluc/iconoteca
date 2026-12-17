package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowApps20: ImageVector
    get() {
        if (_WindowApps20 != null) {
            return _WindowApps20!!
        }
        _WindowApps20 = ImageVector.Builder(
            name = "WindowApps20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                horizontalLineToRelative(13f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveTo(4f, 6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(10.75f, 2f)
                curveTo(13.78f, 8f, 13f, 8.78f, 13f, 9.75f)
                verticalLineTo(13f)
                horizontalLineTo(9.75f)
                curveTo(8.78f, 13f, 8f, 13.78f, 8f, 14.75f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(6.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(9.75f)
                curveTo(19f, 8.78f, 18.22f, 8f, 17.25f, 8f)
                horizontalLineToRelative(-2.5f)
                close()
                moveTo(18f, 16.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(2.5f)
                close()
                moveToRelative(-4f, -6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(13f)
                horizontalLineToRelative(-4f)
                verticalLineTo(9.75f)
                close()
                moveTo(9.75f, 14f)
                horizontalLineTo(13f)
                verticalLineToRelative(4f)
                horizontalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _WindowApps20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowApps20: ImageVector? = null
