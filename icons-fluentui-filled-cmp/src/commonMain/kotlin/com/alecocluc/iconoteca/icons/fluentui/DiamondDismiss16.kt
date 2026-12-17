package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DiamondDismiss16: ImageVector
    get() {
        if (_DiamondDismiss16 != null) {
            return _DiamondDismiss16!!
        }
        _DiamondDismiss16 = ImageVector.Builder(
            name = "DiamondDismiss16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.23f, 1.23f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 3.54f)
                lineToRelative(-5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.54f, 0f)
                lineToRelative(-5f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -3.54f)
                lineToRelative(5f, -5f)
                close()
                moveToRelative(4.38f, 4.17f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.71f, 0f)
                lineTo(8f, 7.3f)
                lineTo(6.1f, 5.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(7.3f, 8f)
                lineTo(5.4f, 9.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(8f, 8.7f)
                lineToRelative(1.9f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(8.7f, 8f)
                lineToRelative(1.9f, -1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _DiamondDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondDismiss16: ImageVector? = null
