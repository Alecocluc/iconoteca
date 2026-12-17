package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Password32: ImageVector
    get() {
        if (_Password32 != null) {
            return _Password32!!
        }
        _Password32 = ImageVector.Builder(
            name = "Password32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10.5f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 6f)
                horizontalLineToRelative(19f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 21.5f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(5.7f, 2.8f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineTo(7.58f, 16f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, true, false, 1.42f, 1.4f)
                lineTo(9f, 17.42f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(10.42f, 16f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineTo(9f, 14.58f)
                lineToRelative(-1.3f, -1.3f)
                close()
                moveToRelative(6.1f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(1.29f, 1.3f)
                lineToRelative(-1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(1.29f, -1.29f)
                lineToRelative(1.3f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.42f)
                lineTo(17.92f, 16f)
                lineToRelative(1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, -1.4f)
                lineToRelative(-1.29f, 1.29f)
                lineToRelative(-1.3f, -1.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                close()
                moveTo(22f, 17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Password32!!
    }

@Suppress("ObjectPropertyName")
private var _Password32: ImageVector? = null
