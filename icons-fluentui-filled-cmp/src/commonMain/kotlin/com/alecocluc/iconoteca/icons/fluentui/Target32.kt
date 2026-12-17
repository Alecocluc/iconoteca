package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Target32: ImageVector
    get() {
        if (_Target32 != null) {
            return _Target32!!
        }
        _Target32 = ImageVector.Builder(
            name = "Target32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 13.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8.75f)
                arcToRelative(7.25f, 7.25f, 0f, true, false, 0f, 14.5f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, 0f, -14.5f)
                close()
                moveTo(11.25f, 16f)
                arcToRelative(4.75f, 4.75f, 0f, true, true, 9.5f, 0f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -9.5f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 3.75f)
                arcToRelative(12.25f, 12.25f, 0f, true, false, 0f, 24.5f)
                arcToRelative(12.25f, 12.25f, 0f, false, false, 0f, -24.5f)
                close()
                moveTo(6.25f, 16f)
                arcToRelative(9.75f, 9.75f, 0f, true, true, 19.5f, 0f)
                arcToRelative(9.75f, 9.75f, 0f, false, true, -19.5f, 0f)
                close()
            }
        }.build()
        return _Target32!!
    }

@Suppress("ObjectPropertyName")
private var _Target32: ImageVector? = null
