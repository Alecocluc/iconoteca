package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareAndroid24: ImageVector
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
                moveTo(17f, 3f)
                arcToRelative(3f, 3f, 0f, true, true, -2.15f, 5.1f)
                lineTo(9.4f, 11.2f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 1.58f)
                lineToRelative(5.45f, 3.12f)
                arcTo(2.99f, 2.99f, 0f, false, true, 20f, 18f)
                arcToRelative(3f, 3f, 0f, true, true, -5.9f, -0.79f)
                lineTo(8.66f, 14.1f)
                arcTo(2.99f, 2.99f, 0f, false, true, 3.5f, 12f)
                arcToRelative(3f, 3f, 0f, false, true, 5.15f, -2.1f)
                lineTo(14.1f, 6.8f)
                arcTo(3f, 3f, 0f, false, true, 17f, 3f)
                close()
            }
        }.build()
        return _ShareAndroid24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid24: ImageVector? = null
