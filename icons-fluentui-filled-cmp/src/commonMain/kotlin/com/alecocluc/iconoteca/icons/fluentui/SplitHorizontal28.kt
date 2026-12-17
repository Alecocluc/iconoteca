package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SplitHorizontal28: ImageVector
    get() {
        if (_SplitHorizontal28 != null) {
            return _SplitHorizontal28!!
        }
        _SplitHorizontal28 = ImageVector.Builder(
            name = "SplitHorizontal28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(22.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(2.75f)
                close()
                moveToRelative(18.5f, -11f)
                arcTo(2.75f, 2.75f, 0f, false, true, 24f, 4.75f)
                verticalLineTo(12f)
                horizontalLineTo(4f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.75f, 2f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(4f, 22.75f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(7.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -2.75f, 2.75f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 22.75f)
                close()
            }
        }.build()
        return _SplitHorizontal28!!
    }

@Suppress("ObjectPropertyName")
private var _SplitHorizontal28: ImageVector? = null
