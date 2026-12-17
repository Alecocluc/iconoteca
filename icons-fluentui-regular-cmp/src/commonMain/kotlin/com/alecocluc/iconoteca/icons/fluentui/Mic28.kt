package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mic28: ImageVector
    get() {
        if (_Mic28 != null) {
            return _Mic28!!
        }
        _Mic28 = ImageVector.Builder(
            name = "Mic28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.5f)
                verticalLineToRelative(8f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                verticalLineToRelative(-8f)
                arcTo(4.5f, 4.5f, 0f, false, false, 14f, 2f)
                close()
                moveToRelative(-3f, 4.5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineToRelative(-8f)
                close()
                moveToRelative(-3.5f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                arcToRelative(8f, 8f, 0f, false, false, 7.25f, 7.97f)
                verticalLineToRelative(2.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-2.78f)
                arcTo(8f, 8f, 0f, false, false, 22f, 14.5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(0.75f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                verticalLineToRelative(-0.75f)
                close()
            }
        }.build()
        return _Mic28!!
    }

@Suppress("ObjectPropertyName")
private var _Mic28: ImageVector? = null
