package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowFour24: ImageVector
    get() {
        if (_LayoutRowFour24 != null) {
            return _LayoutRowFour24!!
        }
        _LayoutRowFour24 = ImageVector.Builder(
            name = "LayoutRowFour24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 8f)
                verticalLineToRelative(3.25f)
                horizontalLineToRelative(18f)
                verticalLineTo(8f)
                horizontalLineTo(3f)
                close()
                moveToRelative(18f, -1.5f)
                verticalLineToRelative(-0.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(0.25f)
                horizontalLineToRelative(18f)
                close()
                moveTo(3f, 16f)
                verticalLineToRelative(-3.25f)
                horizontalLineToRelative(18f)
                verticalLineTo(16f)
                horizontalLineTo(3f)
                close()
                moveToRelative(0f, 1.5f)
                verticalLineToRelative(0.25f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-0.25f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _LayoutRowFour24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowFour24: ImageVector? = null
