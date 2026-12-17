package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPercent24: ImageVector
    get() {
        if (_TextPercent24 != null) {
            return _TextPercent24!!
        }
        _TextPercent24 = ImageVector.Builder(
            name = "TextPercent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.96f, 3.17f)
                arcToRelative(1f, 1f, 0f, false, true, 0.27f, 1.39f)
                lineToRelative(-10.8f, 16f)
                arcToRelative(1f, 1f, 0f, true, true, -1.65f, -1.12f)
                lineToRelative(10.79f, -16f)
                arcToRelative(1f, 1f, 0f, false, true, 1.39f, -0.27f)
                close()
                moveTo(6.5f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(-4f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(13f, 10f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _TextPercent24!!
    }

@Suppress("ObjectPropertyName")
private var _TextPercent24: ImageVector? = null
