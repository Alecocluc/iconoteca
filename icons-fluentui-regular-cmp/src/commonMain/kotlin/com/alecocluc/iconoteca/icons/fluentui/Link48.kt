package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Link48: ImageVector
    get() {
        if (_Link48 != null) {
            return _Link48!!
        }
        _Link48 = ImageVector.Builder(
            name = "Link48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34f, 14f)
                arcToRelative(10f, 10f, 0f, false, true, 0.28f, 20f)
                horizontalLineToRelative(-6.03f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.13f, -2.5f)
                horizontalLineTo(34f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0.24f, -15f)
                horizontalLineToRelative(-5.99f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.13f, -2.5f)
                horizontalLineTo(34f)
                close()
                moveToRelative(-14.25f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.13f, 2.5f)
                horizontalLineTo(14f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -0.24f, 15f)
                horizontalLineToRelative(5.99f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.13f, 2.5f)
                horizontalLineTo(14f)
                arcToRelative(10f, 10f, 0f, false, true, -0.28f, -20f)
                horizontalLineToRelative(6.03f)
                close()
                moveTo(13f, 22.75f)
                horizontalLineToRelative(22f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.13f, 2.5f)
                horizontalLineTo(13f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.13f, -2.5f)
                horizontalLineTo(35f)
                horizontalLineTo(13f)
                close()
            }
        }.build()
        return _Link48!!
    }

@Suppress("ObjectPropertyName")
private var _Link48: ImageVector? = null
