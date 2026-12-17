package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowCounterclockwiseInfo32: ImageVector
    get() {
        if (_ArrowCounterclockwiseInfo32 != null) {
            return _ArrowCounterclockwiseInfo32!!
        }
        _ArrowCounterclockwiseInfo32 = ImageVector.Builder(
            name = "ArrowCounterclockwiseInfo32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29f, 16.29f)
                arcToRelative(9.02f, 9.02f, 0f, false, false, -2.05f, -1.38f)
                arcTo(11f, 11f, 0f, false, false, 8.45f, 8f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(2.62f)
                arcToRelative(13f, 13f, 0f, false, true, 22f, 9.67f)
                close()
                moveTo(16f, 29f)
                horizontalLineToRelative(0.29f)
                arcToRelative(9.02f, 9.02f, 0f, false, true, -1.38f, -2.05f)
                arcToRelative(11f, 11f, 0f, false, true, -9.87f, -11.87f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, -0.16f)
                arcTo(13f, 13f, 0f, false, false, 16f, 29f)
                close()
                moveToRelative(-0.5f, -6f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -15f, 0f)
                close()
                moveToRelative(6.75f, 4.25f)
                verticalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                close()
                moveTo(22f, 19f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _ArrowCounterclockwiseInfo32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowCounterclockwiseInfo32: ImageVector? = null
