package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicRecord28: ImageVector
    get() {
        if (_MicRecord28 != null) {
            return _MicRecord28!!
        }
        _MicRecord28 = ImageVector.Builder(
            name = "MicRecord28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                verticalLineToRelative(7.12f)
                arcTo(7.51f, 7.51f, 0f, false, false, 13.15f, 19f)
                horizontalLineTo(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, -4.5f)
                verticalLineToRelative(-8f)
                close()
                moveTo(13.02f, 21f)
                horizontalLineTo(13f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -6.5f, -6.5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                arcToRelative(8f, 8f, 0f, false, false, 7.25f, 7.97f)
                verticalLineToRelative(2.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.48f)
                arcToRelative(7.46f, 7.46f, 0f, false, true, -0.73f, -2.77f)
                close()
                moveToRelative(7.48f, 4.5f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, 7f)
                close()
            }
        }.build()
        return _MicRecord28!!
    }

@Suppress("ObjectPropertyName")
private var _MicRecord28: ImageVector? = null
