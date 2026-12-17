package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowApps48: ImageVector
    get() {
        if (_WindowApps48 != null) {
            return _WindowApps48!!
        }
        _WindowApps48 = ImageVector.Builder(
            name = "WindowApps48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                horizontalLineToRelative(-5.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(31f)
                verticalLineTo(18f)
                horizontalLineTo(42f)
                verticalLineToRelative(-5.75f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveToRelative(27.25f, 8f)
                horizontalLineToRelative(-31f)
                verticalLineToRelative(-1.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(14f)
                close()
                moveToRelative(-4f, 6f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-8f)
                arcTo(3.75f, 3.75f, 0f, false, false, 20f, 35.5f)
                verticalLineToRelative(6.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 23.75f, 46f)
                horizontalLineToRelative(16f)
                curveTo(43.2f, 46f, 46f, 43.2f, 46f, 39.75f)
                verticalLineToRelative(-16f)
                arcTo(3.75f, 3.75f, 0f, false, false, 42.25f, 20f)
                horizontalLineTo(35.5f)
                close()
                moveToRelative(-1.25f, 3.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(6.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(-9.25f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(9.25f, 10.5f)
                verticalLineToRelative(5.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(-9.25f)
                horizontalLineToRelative(9.25f)
                close()
                moveToRelative(-19.75f, 0f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(9.25f)
                horizontalLineToRelative(-8f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(35.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _WindowApps48!!
    }

@Suppress("ObjectPropertyName")
private var _WindowApps48: ImageVector? = null
