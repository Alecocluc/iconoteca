package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareAndroid32: ImageVector
    get() {
        if (_ShareAndroid32 != null) {
            return _ShareAndroid32!!
        }
        _ShareAndroid32 = ImageVector.Builder(
            name = "ShareAndroid32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 7.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(24.5f, 3f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.37f, 5.57f)
                lineToRelative(-9.15f, 4.57f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 5.72f)
                lineToRelative(9.15f, 4.57f)
                arcTo(4.51f, 4.51f, 0f, false, false, 24.5f, 29f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -3.48f, -7.36f)
                lineToRelative(-9.15f, -4.57f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, 0f, -2.14f)
                lineToRelative(9.15f, -4.57f)
                arcTo(4.5f, 4.5f, 0f, true, false, 24.5f, 3f)
                close()
                moveTo(5f, 16f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(19.5f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _ShareAndroid32!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid32: ImageVector? = null
