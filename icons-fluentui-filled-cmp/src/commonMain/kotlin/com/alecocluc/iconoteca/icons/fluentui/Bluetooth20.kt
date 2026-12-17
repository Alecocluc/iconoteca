package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bluetooth20: ImageVector
    get() {
        if (_Bluetooth20 != null) {
            return _Bluetooth20!!
        }
        _Bluetooth20 = ImageVector.Builder(
            name = "Bluetooth20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.46f, 2.06f)
                curveToRelative(0.28f, -0.12f, 0.6f, -0.05f, 0.82f, 0.16f)
                lineToRelative(4f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.06f, 1.11f)
                lineTo(10.94f, 10f)
                lineToRelative(3.28f, 2.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.06f, 1.11f)
                lineToRelative(-4f, 4f)
                arcTo(0.75f, 0.75f, 0f, false, true, 9f, 17.25f)
                verticalLineToRelative(-5.67f)
                lineToRelative(-2.78f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.94f, -1.16f)
                lineTo(8.56f, 10f)
                lineTo(5.28f, 7.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0.94f, -1.16f)
                lineTo(9f, 8.42f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.3f, 0.18f, -0.58f, 0.46f, -0.7f)
                close()
                moveToRelative(1.04f, 9.52f)
                verticalLineToRelative(3.86f)
                lineToRelative(2.13f, -2.13f)
                lineToRelative(-2.13f, -1.73f)
                close()
                moveToRelative(0f, -3.16f)
                lineToRelative(2.13f, -1.73f)
                lineToRelative(-2.13f, -2.13f)
                verticalLineToRelative(3.86f)
                close()
            }
        }.build()
        return _Bluetooth20!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth20: ImageVector? = null
