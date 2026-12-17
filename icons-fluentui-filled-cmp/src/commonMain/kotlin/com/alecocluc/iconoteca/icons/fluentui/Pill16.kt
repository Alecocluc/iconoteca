package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pill16: ImageVector
    get() {
        if (_Pill16 != null) {
            return _Pill16!!
        }
        _Pill16 = ImageVector.Builder(
            name = "Pill16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.05f)
                arcTo(3.5f, 3.5f, 0f, true, true, 12.95f, 8f)
                lineTo(8f, 12.95f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3.05f, 8f)
                lineTo(8f, 3.05f)
                close()
                moveToRelative(2.12f, 6.36f)
                lineToRelative(2.12f, -2.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.53f, -3.53f)
                lineTo(6.59f, 5.88f)
                lineToRelative(3.53f, 3.53f)
                close()
                moveToRelative(-2.27f, 1.44f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                close()
            }
        }.build()
        return _Pill16!!
    }

@Suppress("ObjectPropertyName")
private var _Pill16: ImageVector? = null
