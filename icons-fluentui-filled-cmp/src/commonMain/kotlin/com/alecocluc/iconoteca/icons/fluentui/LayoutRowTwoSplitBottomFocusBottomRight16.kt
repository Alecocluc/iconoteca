package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwoSplitBottomFocusBottomRight16: ImageVector
    get() {
        if (_LayoutRowTwoSplitBottomFocusBottomRight16 != null) {
            return _LayoutRowTwoSplitBottomFocusBottomRight16!!
        }
        _LayoutRowTwoSplitBottomFocusBottomRight16 = ImageVector.Builder(
            name = "LayoutRowTwoSplitBottomFocusBottomRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineToRelative(7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                close()
                moveTo(3f, 4.5f)
                curveTo(3f, 3.67f, 3.67f, 3f, 4.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                horizontalLineTo(3f)
                verticalLineToRelative(-3f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineToRelative(5f)
                verticalLineTo(13f)
                horizontalLineTo(4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 11.5f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _LayoutRowTwoSplitBottomFocusBottomRight16!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwoSplitBottomFocusBottomRight16: ImageVector? = null
