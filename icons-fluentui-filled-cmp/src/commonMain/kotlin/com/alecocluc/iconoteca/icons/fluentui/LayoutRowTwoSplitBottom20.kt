package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwoSplitBottom20: ImageVector
    get() {
        if (_LayoutRowTwoSplitBottom20 != null) {
            return _LayoutRowTwoSplitBottom20!!
        }
        _LayoutRowTwoSplitBottom20 = ImageVector.Builder(
            name = "LayoutRowTwoSplitBottom20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(14f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(11f, 7.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineTo(17f)
                horizontalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineToRelative(-3.5f)
                close()
                moveToRelative(-7.5f, 0f)
                horizontalLineTo(3f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _LayoutRowTwoSplitBottom20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwoSplitBottom20: ImageVector? = null
