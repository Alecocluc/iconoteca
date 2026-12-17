package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MicProhibited28: ImageVector
    get() {
        if (_MicProhibited28 != null) {
            return _MicProhibited28!!
        }
        _MicProhibited28 = ImageVector.Builder(
            name = "MicProhibited28",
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
                curveToRelative(-0.54f, 0.24f, -1.04f, 0.53f, -1.5f, 0.88f)
                verticalLineToRelative(-8f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3.66f, 2.93f)
                curveToRelative(-0.23f, 0.5f, -0.4f, 1.02f, -0.51f, 1.57f)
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
                moveToRelative(7.48f, 6f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, -13f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0f, 13f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, -2.97f, -0.97f)
                lineToRelative(7f, -7f)
                arcToRelative(5f, 5f, 0f, false, true, -4.03f, 7.97f)
                close()
                moveToRelative(2.97f, -9.03f)
                lineToRelative(-7f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 7f, -7f)
                close()
            }
        }.build()
        return _MicProhibited28!!
    }

@Suppress("ObjectPropertyName")
private var _MicProhibited28: ImageVector? = null
