package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Options48: ImageVector
    get() {
        if (_Options48 != null) {
            return _Options48!!
        }
        _Options48 = ImageVector.Builder(
            name = "Options48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 29.5f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 6.13f, 5f)
                horizontalLineToRelative(18.87f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(23.87f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -12.25f, 0f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(6.38f)
                curveToRelative(0.57f, -2.85f, 3.1f, -5f, 6.12f, -5f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 0f, 7.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0f, -7.5f)
                close()
                moveToRelative(12.5f, -26f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 6.13f, 5f)
                horizontalLineToRelative(6.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-6.38f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -12.24f, 0f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(18.88f)
                curveToRelative(0.57f, -2.85f, 3.1f, -5f, 6.12f, -5f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 0f, 7.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0f, -7.5f)
                close()
            }
        }.build()
        return _Options48!!
    }

@Suppress("ObjectPropertyName")
private var _Options48: ImageVector? = null
