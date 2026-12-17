package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowApps28: ImageVector
    get() {
        if (_WindowApps28 != null) {
            return _WindowApps28!!
        }
        _WindowApps28 = ImageVector.Builder(
            name = "WindowApps28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 6.75f, 3f)
                horizontalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 25f, 6.75f)
                verticalLineToRelative(4.26f)
                lineToRelative(-0.25f, -0.01f)
                horizontalLineTo(23.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-19f)
                verticalLineToRelative(11.75f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineTo(11f)
                verticalLineTo(25f)
                horizontalLineTo(6.76f)
                arcTo(3.75f, 3.75f, 0f, false, true, 3f, 21.25f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(20.5f, 0f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(6.75f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(19f)
                verticalLineTo(6.75f)
                close()
                moveToRelative(-5f, 11.75f)
                verticalLineToRelative(-4.25f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(4f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-9.5f)
                curveTo(13.01f, 27f, 12f, 26f, 12f, 24.75f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(4.25f)
                close()
                moveToRelative(1.5f, -4.25f)
                verticalLineToRelative(4.25f)
                horizontalLineToRelative(5.5f)
                verticalLineToRelative(-4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                close()
                moveTo(25.5f, 20f)
                horizontalLineTo(20f)
                verticalLineToRelative(5.5f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(20f)
                close()
                moveToRelative(-11.25f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.25f)
                verticalLineTo(20f)
                horizontalLineToRelative(-4.25f)
                close()
            }
        }.build()
        return _WindowApps28!!
    }

@Suppress("ObjectPropertyName")
private var _WindowApps28: ImageVector? = null
