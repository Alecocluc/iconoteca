package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareAndroid20: ImageVector
    get() {
        if (_ShareAndroid20 != null) {
            return _ShareAndroid20!!
        }
        _ShareAndroid20 = ImageVector.Builder(
            name = "ShareAndroid20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0.53f, 1.54f)
                lineTo(7.92f, 9.35f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 1.3f)
                lineToRelative(4.61f, 2.3f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -0.45f, 0.9f)
                lineToRelative(-4.61f, -2.3f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -3.1f)
                lineToRelative(4.61f, -2.3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 5.5f)
                close()
                moveTo(14.5f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(0f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(4f, 10f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -3f, 0f)
                close()
            }
        }.build()
        return _ShareAndroid20!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid20: ImageVector? = null
