package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowFourFocusBottom20: ImageVector
    get() {
        if (_LayoutRowFourFocusBottom20 != null) {
            return _LayoutRowFourFocusBottom20!!
        }
        _LayoutRowFourFocusBottom20 = ImageVector.Builder(
            name = "LayoutRowFourFocusBottom20",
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
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(12f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10f, 3.5f)
                horizontalLineTo(4f)
                verticalLineTo(10f)
                horizontalLineToRelative(12f)
                verticalLineTo(7.5f)
                close()
                moveToRelative(0f, 6f)
                verticalLineTo(11f)
                horizontalLineTo(4f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _LayoutRowFourFocusBottom20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowFourFocusBottom20: ImageVector? = null
