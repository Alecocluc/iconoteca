package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextPercent28: ImageVector
    get() {
        if (_TextPercent28 != null) {
            return _TextPercent28!!
        }
        _TextPercent28 = ImageVector.Builder(
            name = "TextPercent28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.33f, 3.13f)
                curveToRelative(0.35f, 0.23f, 0.44f, 0.7f, 0.2f, 1.04f)
                lineTo(7.72f, 24.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.24f, -0.84f)
                lineToRelative(13.82f, -20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.04f, -0.2f)
                close()
                moveTo(7.5f, 4.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveTo(2.5f, 8f)
                arcToRelative(5f, 5f, 0f, true, true, 10f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, -10f, 0f)
                close()
                moveTo(17f, 20f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveToRelative(3.5f, -5f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
            }
        }.build()
        return _TextPercent28!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent28: ImageVector? = null
