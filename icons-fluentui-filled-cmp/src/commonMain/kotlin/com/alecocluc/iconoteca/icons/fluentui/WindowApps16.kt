package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowApps16: ImageVector
    get() {
        if (_WindowApps16 != null) {
            return _WindowApps16!!
        }
        _WindowApps16 = ImageVector.Builder(
            name = "WindowApps16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, true, 14f, 4.5f)
                verticalLineTo(6f)
                horizontalLineTo(3f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineTo(6f)
                verticalLineToRelative(1f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveTo(12.75f, 7f)
                curveTo(11.78f, 7f, 11f, 7.78f, 11f, 8.75f)
                verticalLineTo(11f)
                horizontalLineTo(8.75f)
                curveTo(7.78f, 11f, 7f, 11.78f, 7f, 12.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(8.75f)
                curveTo(16f, 7.78f, 15.22f, 7f, 14.25f, 7f)
                horizontalLineToRelative(-1.5f)
                close()
                moveTo(11f, 12f)
                verticalLineToRelative(3f)
                horizontalLineTo(8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(11f)
                close()
                moveToRelative(1f, 3f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, -4f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _WindowApps16!!
    }

@Suppress("ObjectPropertyName")
private var _WindowApps16: ImageVector? = null
