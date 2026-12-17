package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareAndroid16: ImageVector
    get() {
        if (_ShareAndroid16 != null) {
            return _ShareAndroid16!!
        }
        _ShareAndroid16 = ImageVector.Builder(
            name = "ShareAndroid16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 0.5f, 1.31f)
                lineTo(5.95f, 7.58f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 0.84f)
                lineToRelative(4.53f, 2.27f)
                arcTo(2f, 2f, 0f, false, true, 14f, 12f)
                arcToRelative(2f, 2f, 0f, true, true, -3.96f, -0.42f)
                lineTo(5.51f, 9.31f)
                arcTo(2f, 2f, 0f, false, true, 2f, 8f)
                arcToRelative(2f, 2f, 0f, false, true, 3.5f, -1.31f)
                lineToRelative(4.54f, -2.27f)
                arcTo(2f, 2f, 0f, false, true, 10f, 4f)
                close()
            }
        }.build()
        return _ShareAndroid16!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid16: ImageVector? = null
