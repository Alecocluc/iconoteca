package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Eye24: ImageVector
    get() {
        if (_Eye24 != null) {
            return _Eye24!!
        }
        _Eye24 = ImageVector.Builder(
            name = "Eye24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 9f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(0f, -5f)
                arcToRelative(10f, 10f, 0f, false, true, 9.7f, 7.56f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.45f, 0.37f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -16.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.45f, -0.36f)
                arcTo(10f, 10f, 0f, false, true, 12f, 5.5f)
                close()
            }
        }.build()
        return _Eye24!!
    }

@Suppress("ObjectPropertyName")
private var _Eye24: ImageVector? = null
