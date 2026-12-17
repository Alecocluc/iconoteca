package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowThreeFocusTop20: ImageVector
    get() {
        if (_LayoutRowThreeFocusTop20 != null) {
            return _LayoutRowThreeFocusTop20!!
        }
        _LayoutRowThreeFocusTop20 = ImageVector.Builder(
            name = "LayoutRowThreeFocusTop20",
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
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(10f, 9f)
                horizontalLineTo(4f)
                verticalLineTo(8f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(0f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _LayoutRowThreeFocusTop20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowThreeFocusTop20: ImageVector? = null
