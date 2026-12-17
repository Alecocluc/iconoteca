package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bluetooth48: ImageVector
    get() {
        if (_Bluetooth48 != null) {
            return _Bluetooth48!!
        }
        _Bluetooth48 = ImageVector.Builder(
            name = "Bluetooth48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.89f, 4.13f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.61f, 0.26f)
                lineToRelative(10f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0.03f, 2.2f)
                lineTo(25.68f, 24f)
                lineToRelative(8.85f, 8.41f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.03f, 2.2f)
                lineToRelative(-10f, 9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 22f, 42.5f)
                verticalLineToRelative(-15f)
                lineToRelative(-7.47f, 7.09f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -2.06f, -2.18f)
                lineTo(21.32f, 24f)
                lineToRelative(-8.85f, -8.41f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.06f, -2.18f)
                lineToRelative(7.47f, 7.1f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.6f, 0.35f, -1.13f, 0.89f, -1.37f)
                close()
                moveTo(25f, 27.49f)
                verticalLineToRelative(11.64f)
                lineToRelative(6.3f, -5.66f)
                lineToRelative(-6.3f, -5.98f)
                close()
                moveToRelative(0f, -6.98f)
                lineToRelative(6.3f, -5.98f)
                lineTo(25f, 8.87f)
                verticalLineTo(20.5f)
                close()
            }
        }.build()
        return _Bluetooth48!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth48: ImageVector? = null
