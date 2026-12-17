package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SplitVertical32: ImageVector
    get() {
        if (_SplitVertical32 != null) {
            return _SplitVertical32!!
        }
        _SplitVertical32 = ImageVector.Builder(
            name = "SplitVertical32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 29f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(26f)
                close()
                moveToRelative(11.5f, -3f)
                horizontalLineToRelative(-8f)
                verticalLineTo(6f)
                horizontalLineToRelative(8f)
                arcTo(3.5f, 3.5f, 0f, false, true, 30f, 9.5f)
                verticalLineToRelative(13f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                close()
                moveToRelative(-13f, -20f)
                horizontalLineToRelative(-8f)
                arcTo(3.5f, 3.5f, 0f, false, false, 2f, 9.5f)
                verticalLineToRelative(13f)
                arcTo(3.5f, 3.5f, 0f, false, false, 5.5f, 26f)
                horizontalLineToRelative(8f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _SplitVertical32!!
    }

@Suppress("ObjectPropertyName")
private var _SplitVertical32: ImageVector? = null
