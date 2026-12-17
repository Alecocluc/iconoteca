package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AppShortcut: ImageVector
    get() {
        if (_AppShortcut != null) {
            return _AppShortcut!!
        }
        _AppShortcut = ImageVector.Builder(
            name = "AppShortcut",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 18f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineTo(1f)
                horizontalLineTo(5f)
                verticalLineToRelative(22f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-6f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(3.38f, -8.38f)
                lineTo(21f, 11f)
                lineToRelative(0.62f, -1.38f)
                lineTo(23f, 9f)
                lineToRelative(-1.38f, -0.62f)
                lineTo(21f, 7f)
                lineToRelative(-0.62f, 1.38f)
                lineTo(19f, 9f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16f, 8f)
                lineToRelative(-1.25f, 2.75f)
                lineTo(12f, 12f)
                lineToRelative(2.75f, 1.25f)
                lineTo(16f, 16f)
                lineToRelative(1.25f, -2.75f)
                lineTo(20f, 12f)
                lineToRelative(-2.75f, -1.25f)
                close()
                moveToRelative(5f, 5f)
                lineToRelative(-0.62f, 1.38f)
                lineTo(19f, 15f)
                lineToRelative(1.38f, 0.62f)
                lineTo(21f, 17f)
                lineToRelative(0.62f, -1.38f)
                lineTo(23f, 15f)
                lineToRelative(-1.38f, -0.62f)
                close()
            }
        }.build()
        return _AppShortcut!!
    }

@Suppress("ObjectPropertyName")
private var _AppShortcut: ImageVector? = null
