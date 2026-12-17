package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Games28: ImageVector
    get() {
        if (_Games28 != null) {
            return _Games28!!
        }
        _Games28 = ImageVector.Builder(
            name = "Games28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 16.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveToRelative(1.5f, -2.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveToRelative(-14f, -0.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(8f)
                verticalLineToRelative(-1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(14.5f)
                horizontalLineTo(6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(2f, 14f)
                curveToRelative(0f, -4.7f, 3.8f, -8.5f, 8.5f, -8.5f)
                horizontalLineToRelative(7f)
                arcToRelative(8.5f, 8.5f, 0f, true, true, 0f, 17f)
                horizontalLineToRelative(-7f)
                arcTo(8.5f, 8.5f, 0f, false, true, 2f, 14f)
                close()
                moveToRelative(8.5f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _Games28!!
    }

@Suppress("ObjectPropertyName")
private var _Games28: ImageVector? = null
