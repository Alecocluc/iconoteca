package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareAndroid32: ImageVector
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
                moveTo(20f, 7.5f)
                curveToRelative(0f, 0.37f, 0.04f, 0.73f, 0.13f, 1.07f)
                lineToRelative(-9.15f, 4.57f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 5.72f)
                lineToRelative(9.15f, 4.57f)
                arcTo(4.51f, 4.51f, 0f, false, false, 24.5f, 29f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -3.48f, -7.36f)
                lineToRelative(-9.15f, -4.57f)
                arcToRelative(4.51f, 4.51f, 0f, false, false, 0f, -2.14f)
                lineToRelative(9.15f, -4.57f)
                arcTo(4.5f, 4.5f, 0f, true, false, 20f, 7.5f)
                close()
            }
        }.build()
        return _ShareAndroid32!!
    }

@Suppress("ObjectPropertyName")
private var _ShareAndroid32: ImageVector? = null
