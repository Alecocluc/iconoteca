package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowTwoSplitTopFocusBottom20: ImageVector
    get() {
        if (_LayoutRowTwoSplitTopFocusBottom20 != null) {
            return _LayoutRowTwoSplitTopFocusBottom20!!
        }
        _LayoutRowTwoSplitTopFocusBottom20 = ImageVector.Builder(
            name = "LayoutRowTwoSplitTopFocusBottom20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(4f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4.5f, 0f)
                verticalLineToRelative(6f)
                horizontalLineTo(16f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _LayoutRowTwoSplitTopFocusBottom20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowTwoSplitTopFocusBottom20: ImageVector? = null
