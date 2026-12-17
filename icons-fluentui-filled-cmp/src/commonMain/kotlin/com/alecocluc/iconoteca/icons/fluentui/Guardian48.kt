package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guardian48: ImageVector
    get() {
        if (_Guardian48 != null) {
            return _Guardian48!!
        }
        _Guardian48 = ImageVector.Builder(
            name = "Guardian48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.8f, 16.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -4.6f, -10f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.6f, 10f)
                close()
                moveToRelative(10.7f, 9f)
                verticalLineTo(29f)
                arcToRelative(5.98f, 5.98f, 0f, false, true, -1.5f, 3.97f)
                verticalLineToRelative(6.53f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5.75f, 2.68f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 5.75f, -2.68f)
                verticalLineToRelative(-5.74f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.5f, -3.35f)
                verticalLineToRelative(-3.63f)
                arcTo(4.78f, 4.78f, 0f, false, false, 38.22f, 22f)
                horizontalLineTo(27.71f)
                arcToRelative(9.19f, 9.19f, 0f, false, true, 0.79f, 3.5f)
                close()
                moveToRelative(2.32f, -6f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 4.36f, 0f)
                arcToRelative(5f, 5f, 0f, true, false, -4.36f, 0f)
                close()
                moveToRelative(-5.8f, 2.75f)
                curveToRelative(0.62f, 1.02f, 0.98f, 2.22f, 0.98f, 3.5f)
                verticalLineTo(29f)
                arcToRelative(3.28f, 3.28f, 0f, false, true, -0.04f, 0.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.46f, 2.86f)
                verticalLineToRelative(7f)
                arcToRelative(3.63f, 3.63f, 0f, false, true, -6f, 2.74f)
                arcToRelative(3.63f, 3.63f, 0f, false, true, -6f, -2.74f)
                verticalLineToRelative(-7f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 29f)
                verticalLineToRelative(-3.25f)
                arcTo(6.75f, 6.75f, 0f, false, true, 11.75f, 19f)
                horizontalLineToRelative(7.5f)
                arcToRelative(6.74f, 6.74f, 0f, false, true, 5.77f, 3.25f)
                close()
            }
        }.build()
        return _Guardian48!!
    }

@Suppress("ObjectPropertyName")
private var _Guardian48: ImageVector? = null
