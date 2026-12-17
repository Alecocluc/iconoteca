package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicProhibited16: ImageVector
    get() {
        if (_MicProhibited16 != null) {
            return _MicProhibited16!!
        }
        _MicProhibited16 = ImageVector.Builder(
            name = "MicProhibited16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(0.7f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -3.98f, 4.82f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 8f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(1.04f, 6.68f)
                arcTo(3.5f, 3.5f, 0f, false, true, 3f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 3.32f, 4.34f)
                arcToRelative(5.47f, 5.47f, 0f, false, true, -0.28f, -1.16f)
                close()
                moveTo(6f, 10.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -9f, 0f)
                close()
                moveToRelative(2.4f, 2.8f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.9f, 4.9f)
                close()
                moveToRelative(-0.7f, -0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
            }
        }.build()
        return _MicProhibited16!!
    }

@Suppress("ObjectPropertyName")
private var _MicProhibited16: ImageVector? = null
