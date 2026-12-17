package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pill16: ImageVector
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
                moveTo(7.35f, 10.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.5f, -1.5f)
                close()
                moveToRelative(5.6f, -7.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -4.95f, 0f)
                lineTo(3.05f, 8f)
                arcTo(3.5f, 3.5f, 0f, true, false, 8f, 12.95f)
                lineTo(12.95f, 8f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -4.95f)
                close()
                moveTo(5.88f, 6.6f)
                lineToRelative(3.53f, 3.53f)
                lineToRelative(-2.12f, 2.12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -3.53f, -3.53f)
                lineToRelative(2.12f, -2.12f)
                close()
                moveToRelative(6.36f, 0.7f)
                lineToRelative(-2.12f, 2.12f)
                lineTo(6.6f, 5.88f)
                lineTo(8.7f, 3.76f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 3.53f, 3.53f)
                close()
            }
        }.build()
        return _Pill16!!
    }

@Suppress("ObjectPropertyName")
private var _Pill16: ImageVector? = null
