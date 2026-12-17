package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Note48: ImageVector
    get() {
        if (_Note48 != null) {
            return _Note48!!
        }
        _Note48 = ImageVector.Builder(
            name = "Note48",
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
                horizontalLineToRelative(13.68f)
                curveToRelative(1.66f, 0f, 3.25f, -0.66f, 4.42f, -1.83f)
                lineToRelative(9.82f, -9.82f)
                arcTo(6.25f, 6.25f, 0f, false, false, 42f, 25.93f)
                verticalLineTo(12.25f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(8.5f, 12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineTo(26f)
                horizontalLineToRelative(-7.25f)
                arcTo(6.25f, 6.25f, 0f, false, false, 26f, 32.25f)
                verticalLineToRelative(7.25f)
                horizontalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveToRelative(20f, 26.23f)
                verticalLineToRelative(-6.23f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(6.23f)
                lineToRelative(-0.08f, 0.08f)
                lineToRelative(-9.82f, 9.82f)
                lineToRelative(-0.08f, 0.08f)
                close()
            }
        }.build()
        return _Note48!!
    }

@Suppress("ObjectPropertyName")
private var _Note48: ImageVector? = null
