package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mic48: ImageVector
    get() {
        if (_Mic48 != null) {
            return _Mic48!!
        }
        _Mic48 = ImageVector.Builder(
            name = "Mic48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(12f)
                arcToRelative(8f, 8f, 0f, true, false, 16f, 0f)
                verticalLineTo(12f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                close()
                moveToRelative(1f, 33.71f)
                arcToRelative(14f, 14f, 0f, false, false, 13f, -13.96f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(11.5f, 11.5f, 0f, true, true, -23f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 12.5f, 13.92f)
                verticalLineToRelative(5.08f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-5.04f)
                close()
            }
        }.build()
        return _Mic48!!
    }

@Suppress("ObjectPropertyName")
private var _Mic48: ImageVector? = null
