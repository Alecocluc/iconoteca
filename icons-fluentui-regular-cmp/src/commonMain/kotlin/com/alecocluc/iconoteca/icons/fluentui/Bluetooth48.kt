package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bluetooth48: ImageVector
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
                moveTo(23.24f, 4.1f)
                curveToRelative(0.45f, -0.2f, 0.98f, -0.1f, 1.35f, 0.22f)
                lineToRelative(10f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0.03f, 1.82f)
                lineTo(25.54f, 24f)
                lineToRelative(9.08f, 8.85f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.03f, 1.83f)
                lineToRelative(-10f, 9f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.09f, -0.93f)
                verticalLineTo(26.96f)
                lineToRelative(-7.88f, 7.69f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.74f, -1.8f)
                lineTo(21.96f, 24f)
                lineToRelative(-9.08f, -8.86f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.74f, -1.79f)
                lineToRelative(7.88f, 7.69f)
                verticalLineTo(5.25f)
                curveToRelative(0f, -0.5f, 0.3f, -0.94f, 0.74f, -1.14f)
                close()
                moveTo(25f, 26.97f)
                verticalLineToRelative(12.98f)
                lineToRelative(6.92f, -6.23f)
                lineTo(25f, 26.96f)
                close()
                moveToRelative(0f, -5.92f)
                lineToRelative(6.92f, -6.75f)
                lineTo(25f, 8.06f)
                verticalLineToRelative(12.98f)
                close()
            }
        }.build()
        return _Bluetooth48!!
    }

@Suppress("ObjectPropertyName")
private var _Bluetooth48: ImageVector? = null
