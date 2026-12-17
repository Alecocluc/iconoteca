package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareAndroid24: ImageVector
    get() {
        if (_ShareAndroid24 != null) {
            return _ShareAndroid24!!
        }
        _ShareAndroid24 = ImageVector.Builder(
            name = "ShareAndroid24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 2.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -2.6f, 5.85f)
                lineToRelative(-4.56f, 2.6f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 2.1f)
                lineToRelative(4.56f, 2.6f)
                arcTo(3.5f, 3.5f, 0f, false, true, 20.5f, 18f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -6.84f, -1.05f)
                lineToRelative(-4.56f, -2.6f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 12f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 6.1f, -2.35f)
                lineToRelative(4.56f, -2.6f)
                arcTo(3.5f, 3.5f, 0f, false, true, 17f, 2.5f)
                close()
                moveTo(17f, 16f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(6.5f, 10f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(17f, 4f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _ShareAndroid24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid24: ImageVector? = null
