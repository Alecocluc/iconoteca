package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwoSplitBottom24: ImageVector
    get() {
        if (_LayoutRowTwoSplitBottom24 != null) {
            return _LayoutRowTwoSplitBottom24!!
        }
        _LayoutRowTwoSplitBottom24 = ImageVector.Builder(
            name = "LayoutRowTwoSplitBottom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(18f)
                verticalLineToRelative(-5f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(21f, 12.75f)
                horizontalLineToRelative(-8.25f)
                verticalLineTo(21f)
                horizontalLineToRelative(5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(-9.75f, 0f)
                horizontalLineTo(3f)
                verticalLineToRelative(5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-8.25f)
                close()
            }
        }.build()
        return _LayoutRowTwoSplitBottom24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwoSplitBottom24: ImageVector? = null
