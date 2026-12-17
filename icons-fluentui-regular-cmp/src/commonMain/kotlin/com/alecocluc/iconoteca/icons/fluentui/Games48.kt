package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Games48: ImageVector
    get() {
        if (_Games48 != null) {
            return _Games48!!
        }
        _Games48 = ImageVector.Builder(
            name = "Games48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 18f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(23f)
                horizontalLineToRelative(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(17.5f)
                verticalLineToRelative(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                verticalLineTo(25.5f)
                horizontalLineToRelative(-3.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                horizontalLineTo(15f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveTo(32f, 27.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(1.5f, -4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveTo(4f, 24f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineToRelative(12f)
                arcToRelative(14f, 14f, 0f, true, true, 0f, 28f)
                horizontalLineTo(18f)
                arcTo(14f, 14f, 0f, false, true, 4f, 24f)
                close()
                moveToRelative(14f, -11.5f)
                arcToRelative(11.5f, 11.5f, 0f, true, false, 0f, 23f)
                horizontalLineToRelative(12f)
                arcToRelative(11.5f, 11.5f, 0f, true, false, 0f, -23f)
                horizontalLineTo(18f)
                close()
            }
        }.build()
        return _Games48!!
    }

@Suppress("ObjectPropertyName")
private var _Games48: ImageVector? = null
