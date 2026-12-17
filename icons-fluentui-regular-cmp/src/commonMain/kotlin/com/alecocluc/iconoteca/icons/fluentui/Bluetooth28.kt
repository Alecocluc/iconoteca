package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bluetooth28: ImageVector
    get() {
        if (_Bluetooth28 != null) {
            return _Bluetooth28!!
        }
        _Bluetooth28 = ImageVector.Builder(
            name = "Bluetooth28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.46f, 2.06f)
                curveToRelative(0.28f, -0.12f, 0.6f, -0.05f, 0.82f, 0.16f)
                lineToRelative(6f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.04f, 1.1f)
                lineTo(14.9f, 14f)
                lineToRelative(5.35f, 4.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.04f, 1.09f)
                lineToRelative(-6f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.28f, -0.53f)
                verticalLineToRelative(-9.6f)
                lineToRelative(-4.76f, 4.16f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -0.98f, -1.12f)
                lineTo(12.6f, 14f)
                lineTo(7.26f, 9.31f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.98f, -1.12f)
                lineTo(13f, 12.35f)
                verticalLineToRelative(-9.6f)
                curveToRelative(0f, -0.3f, 0.18f, -0.58f, 0.46f, -0.7f)
                close()
                moveToRelative(1.04f, 13.6f)
                verticalLineToRelative(7.78f)
                lineToRelative(4.15f, -4.15f)
                lineToRelative(-4.15f, -3.64f)
                close()
                moveToRelative(0f, -3.31f)
                lineToRelative(4.15f, -3.64f)
                lineToRelative(-4.15f, -4.15f)
                verticalLineToRelative(7.79f)
                close()
            }
        }.build()
        return _Bluetooth28!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth28: ImageVector? = null
