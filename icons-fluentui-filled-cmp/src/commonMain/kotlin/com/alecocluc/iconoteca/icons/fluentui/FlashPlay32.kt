package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FlashPlay32: ImageVector
    get() {
        if (_FlashPlay32 != null) {
            return _FlashPlay32!!
        }
        _FlashPlay32 = ImageVector.Builder(
            name = "FlashPlay32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.9f, 1.37f)
                lineToRelative(-4f, 12f)
                arcTo(2f, 2f, 0f, false, false, 8f, 18f)
                horizontalLineToRelative(2.42f)
                lineToRelative(-2.3f, 8.82f)
                curveToRelative(-0.66f, 2.6f, 2.65f, 4.29f, 4.35f, 2.23f)
                lineToRelative(2.2f, -2.65f)
                arcTo(9f, 9f, 0f, false, true, 24.8f, 14.18f)
                lineToRelative(0.74f, -0.9f)
                arcTo(2f, 2f, 0f, false, false, 24f, 10f)
                horizontalLineToRelative(-3.11f)
                lineToRelative(1.98f, -5.3f)
                arcTo(2f, 2f, 0f, false, false, 21f, 2f)
                horizontalLineToRelative(-9f)
                close()
                moveToRelative(18.5f, 21f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveTo(21f, 26.06f)
                curveToRelative(0f, 0.4f, 0.44f, 0.63f, 0.78f, 0.41f)
                lineToRelative(4.6f, -3.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.83f)
                lineToRelative(-4.6f, -3.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.78f, 0.41f)
                verticalLineToRelative(6.13f)
                close()
            }
        }.build()
        return _FlashPlay32!!
    }

@Suppress("ObjectPropertyName")
private var _FlashPlay32: ImageVector? = null
