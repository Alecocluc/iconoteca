package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPercent32: ImageVector
    get() {
        if (_TextPercent32 != null) {
            return _TextPercent32!!
        }
        _TextPercent32 = ImageVector.Builder(
            name = "TextPercent32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.63f, 3.21f)
                curveToRelative(0.57f, 0.39f, 0.72f, 1.16f, 0.33f, 1.74f)
                lineTo(9.11f, 28.45f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.07f, -1.4f)
                lineToRelative(15.85f, -23.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.74f, -0.34f)
                close()
                moveTo(8.5f, 5.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveTo(2.5f, 9f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveTo(20f, 23f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _TextPercent32!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent32: ImageVector? = null
