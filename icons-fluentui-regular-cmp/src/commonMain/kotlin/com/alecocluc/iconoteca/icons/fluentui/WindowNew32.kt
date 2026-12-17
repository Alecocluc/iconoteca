package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowNew32: ImageVector
    get() {
        if (_WindowNew32 != null) {
            return _WindowNew32!!
        }
        _WindowNew32 = ImageVector.Builder(
            name = "WindowNew32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, true, 29f, 7.5f)
                verticalLineToRelative(13f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.03f, 4.47f)
                arcTo(4.5f, 4.5f, 0f, false, true, 20.5f, 29f)
                horizontalLineToRelative(-10f)
                arcTo(7.5f, 7.5f, 0f, false, true, 3f, 21.5f)
                verticalLineToRelative(-10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.02f, -4.48f)
                arcTo(4.5f, 4.5f, 0f, false, true, 11.5f, 3f)
                horizontalLineToRelative(13f)
                close()
                moveTo(7f, 9.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2f, 2.45f)
                verticalLineToRelative(10f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 5.5f, 5.5f)
                horizontalLineToRelative(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.45f, -2f)
                horizontalLineTo(11.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 7f, 20.5f)
                verticalLineTo(9.05f)
                close()
                moveTo(11.5f, 5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 9f, 7.5f)
                verticalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, false, 24.5f, 5f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(23f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-5.59f)
                lineToRelative(-8.3f, 8.3f)
                arcToRelative(1f, 1f, 0f, true, true, -1.4f, -1.42f)
                lineTo(20.58f, 10f)
                horizontalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _WindowNew32!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNew32: ImageVector? = null
