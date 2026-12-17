package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Ribbon32: ImageVector
    get() {
        if (_Ribbon32 != null) {
            return _Ribbon32!!
        }
        _Ribbon32 = ImageVector.Builder(
            name = "Ribbon32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(10f, 10f, 0f, false, false, -6f, 18f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1.51f, 0.86f)
                lineToRelative(4.49f, -2.7f)
                lineToRelative(4.49f, 2.7f)
                arcTo(1f, 1f, 0f, false, false, 22f, 29f)
                verticalLineToRelative(-9f)
                arcToRelative(9.98f, 9.98f, 0f, false, false, -6f, -18f)
                close()
                moveTo(8f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(12f, 9.17f)
                verticalLineToRelative(6.06f)
                lineToRelative(-3.49f, -2.09f)
                arcToRelative(1f, 1f, 0f, false, false, -1.02f, 0f)
                lineTo(12f, 27.24f)
                verticalLineToRelative(-6.07f)
                arcToRelative(9.97f, 9.97f, 0f, false, false, 8f, 0f)
                close()
            }
        }.build()
        return _Ribbon32!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon32: ImageVector? = null
