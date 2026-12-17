package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DiamondDismiss32: ImageVector
    get() {
        if (_DiamondDismiss32 != null) {
            return _DiamondDismiss32!!
        }
        _DiamondDismiss32 = ImageVector.Builder(
            name = "DiamondDismiss32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.82f, 2.32f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 6.36f, 0f)
                lineToRelative(10.5f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 6.36f)
                lineToRelative(-10.5f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.36f, 0f)
                lineToRelative(-10.5f, -10.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -6.36f)
                lineToRelative(10.5f, -10.5f)
                close()
                moveToRelative(4.95f, 1.41f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineToRelative(-10.5f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 3.54f)
                lineToRelative(10.5f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.54f, 0f)
                lineToRelative(10.5f, -10.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -3.54f)
                lineToRelative(-10.5f, -10.5f)
                close()
                moveToRelative(2.02f, 7.06f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, 1.42f)
                lineTo(17.4f, 16f)
                lineToRelative(3.8f, 3.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineTo(16f, 17.42f)
                lineToRelative(-3.8f, 3.8f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.42f)
                lineTo(14.58f, 16f)
                lineToRelative(-3.8f, -3.8f)
                arcToRelative(1f, 1f, 0f, true, true, 1.42f, -1.4f)
                lineTo(16f, 14.58f)
                lineToRelative(3.8f, -3.8f)
                close()
            }
        }.build()
        return _DiamondDismiss32!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondDismiss32: ImageVector? = null
