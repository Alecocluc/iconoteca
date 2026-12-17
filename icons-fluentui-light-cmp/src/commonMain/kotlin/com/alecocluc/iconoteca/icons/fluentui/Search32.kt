package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Search32: ImageVector
    get() {
        if (_Search32 != null) {
            return _Search32!!
        }
        _Search32 = ImageVector.Builder(
            name = "Search32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.37f, 6.37f)
                arcToRelative(11.5f, 11.5f, 0f, false, true, 16.6f, 15.9f)
                lineToRelative(6.88f, 6.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-6.88f, -6.87f)
                arcTo(11.5f, 11.5f, 0f, false, true, 6.37f, 6.37f)
                close()
                moveToRelative(15.55f, 0.7f)
                arcTo(10.5f, 10.5f, 0f, true, false, 7.08f, 21.94f)
                arcTo(10.5f, 10.5f, 0f, false, false, 21.92f, 7.08f)
                close()
            }
        }.build()
        return _Search32!!
    }

@Suppress("ObjectPropertyName")
private var _Search32: ImageVector? = null
