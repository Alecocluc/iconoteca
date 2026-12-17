package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlashPlay32: ImageVector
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
                moveTo(10.1f, 3.37f)
                arcTo(2f, 2f, 0f, false, true, 12f, 2f)
                horizontalLineToRelative(9f)
                arcToRelative(2f, 2f, 0f, false, true, 1.87f, 2.7f)
                lineTo(20.9f, 10f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, 1.54f, 3.28f)
                lineToRelative(-0.75f, 0.9f)
                arcToRelative(9.04f, 9.04f, 0f, false, false, -2.47f, -0.15f)
                lineTo(24f, 12f)
                horizontalLineToRelative(-4.56f)
                arcToRelative(1f, 1f, 0f, false, true, -0.93f, -1.35f)
                lineTo(21f, 4f)
                horizontalLineToRelative(-9f)
                lineTo(8f, 16f)
                horizontalLineToRelative(3.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.98f, 1.25f)
                lineToRelative(-2.62f, 10.08f)
                curveToRelative(-0.13f, 0.51f, 0.53f, 0.85f, 0.87f, 0.44f)
                lineTo(14.06f, 24f)
                curveToRelative(0.09f, 0.84f, 0.3f, 1.65f, 0.6f, 2.4f)
                lineToRelative(-2.19f, 2.65f)
                curveToRelative(-1.7f, 2.06f, -5.01f, 0.36f, -4.34f, -2.23f)
                lineTo(10.42f, 18f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, true, -1.9f, -2.63f)
                lineToRelative(4f, -12f)
                close()
                moveTo(30.5f, 23f)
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
