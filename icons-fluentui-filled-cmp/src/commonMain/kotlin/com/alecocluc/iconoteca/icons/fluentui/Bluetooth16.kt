package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bluetooth16: ImageVector
    get() {
        if (_Bluetooth16 != null) {
            return _Bluetooth16!!
        }
        _Bluetooth16 = ImageVector.Builder(
            name = "Bluetooth16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.41f, 1.08f)
                curveToRelative(0.26f, -0.13f, 0.56f, -0.1f, 0.79f, 0.07f)
                lineToRelative(4f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.02f, 1.18f)
                lineTo(8.94f, 8f)
                lineToRelative(3.28f, 2.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.02f, 1.18f)
                lineToRelative(-4f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.2f, -0.6f)
                verticalLineTo(9.58f)
                lineToRelative(-2.78f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.94f, -1.16f)
                lineTo(6.56f, 8f)
                lineTo(3.28f, 5.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.94f, -1.16f)
                lineTo(7f, 6.42f)
                verticalLineTo(1.75f)
                curveToRelative(0f, -0.28f, 0.16f, -0.54f, 0.41f, -0.67f)
                close()
                moveToRelative(1.09f, 8.5f)
                verticalLineToRelative(3.17f)
                lineToRelative(2.03f, -1.52f)
                lineTo(8.5f, 9.58f)
                close()
                moveToRelative(0f, -3.16f)
                lineToRelative(2.03f, -1.65f)
                lineTo(8.5f, 3.25f)
                verticalLineToRelative(3.17f)
                close()
            }
        }.build()
        return _Bluetooth16!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth16: ImageVector? = null
