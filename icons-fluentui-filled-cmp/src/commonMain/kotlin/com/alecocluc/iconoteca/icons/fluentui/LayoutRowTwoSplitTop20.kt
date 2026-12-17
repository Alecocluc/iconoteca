package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwoSplitTop20: ImageVector
    get() {
        if (_LayoutRowTwoSplitTop20 != null) {
            return _LayoutRowTwoSplitTop20!!
        }
        _LayoutRowTwoSplitTop20 = ImageVector.Builder(
            name = "LayoutRowTwoSplitTop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 9.5f)
                verticalLineTo(3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(6.5f)
                close()
                moveToRelative(1f, 0f)
                horizontalLineTo(17f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(6.5f)
                close()
                moveToRelative(6.5f, 1f)
                horizontalLineTo(3f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _LayoutRowTwoSplitTop20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwoSplitTop20: ImageVector? = null
