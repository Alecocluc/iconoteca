package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DiamondDismiss16: ImageVector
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
                moveToRelative(2.83f, 0.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 0f)
                lineToRelative(-5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.13f)
                lineToRelative(5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineToRelative(-5f, -5f)
                close()
                moveTo(9.9f, 5.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(8.7f, 8f)
                lineToRelative(1.9f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8f, 8.7f)
                lineToRelative(-1.9f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(7.3f, 8f)
                lineTo(5.4f, 6.1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineTo(8f, 7.3f)
                lineToRelative(1.9f, -1.9f)
                close()
            }
        }.build()
        return _DiamondDismiss16!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondDismiss16: ImageVector? = null
