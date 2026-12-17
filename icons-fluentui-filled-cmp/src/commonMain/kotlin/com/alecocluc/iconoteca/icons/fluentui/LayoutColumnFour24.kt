package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnFour24: ImageVector
    get() {
        if (_LayoutColumnFour24 != null) {
            return _LayoutColumnFour24!!
        }
        _LayoutColumnFour24 = ImageVector.Builder(
            name = "LayoutColumnFour24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 21f)
                horizontalLineToRelative(3.25f)
                verticalLineTo(3f)
                horizontalLineTo(8f)
                verticalLineToRelative(18f)
                close()
                moveTo(6.5f, 3f)
                horizontalLineToRelative(-0.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(0.25f)
                verticalLineTo(3f)
                close()
                moveTo(16f, 21f)
                horizontalLineToRelative(-3.25f)
                verticalLineTo(3f)
                horizontalLineTo(16f)
                verticalLineToRelative(18f)
                close()
                moveToRelative(1.5f, 0f)
                horizontalLineToRelative(0.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineToRelative(-0.25f)
                verticalLineToRelative(18f)
                close()
            }
        }.build()
        return _LayoutColumnFour24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFour24: ImageVector? = null
