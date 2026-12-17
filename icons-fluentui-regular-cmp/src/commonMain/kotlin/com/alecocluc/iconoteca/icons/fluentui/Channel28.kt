package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Channel28: ImageVector
    get() {
        if (_Channel28 != null) {
            return _Channel28!!
        }
        _Channel28 = ImageVector.Builder(
            name = "Channel28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 8.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.5f, 0f)
                close()
                moveToRelative(1f, 2.65f)
                verticalLineToRelative(9.35f)
                curveTo(3f, 23.1f, 4.9f, 25f, 7.25f, 25f)
                horizontalLineToRelative(13.5f)
                curveTo(23.1f, 25f, 25f, 23.1f, 25f, 20.75f)
                verticalLineTo(7.25f)
                curveTo(25f, 4.9f, 23.1f, 3f, 20.75f, 3f)
                horizontalLineTo(7.25f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.08f, 3.06f)
                arcToRelative(2.76f, 2.76f, 0f, false, true, 1.55f, 0.12f)
                arcTo(2.75f, 2.75f, 0f, false, true, 7.25f, 4.5f)
                horizontalLineToRelative(13.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.75f, 2.75f)
                verticalLineToRelative(13.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineTo(7.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, -2.75f)
                verticalLineTo(11.4f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveToRelative(6.75f, -0.4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveTo(9f, 15.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Channel28!!
    }

@Suppress("ObjectPropertyName")
private var _Channel28: ImageVector? = null
