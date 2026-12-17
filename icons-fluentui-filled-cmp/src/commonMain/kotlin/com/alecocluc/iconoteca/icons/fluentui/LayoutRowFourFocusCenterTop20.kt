package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowFourFocusCenterTop20: ImageVector
    get() {
        if (_LayoutRowFourFocusCenterTop20 != null) {
            return _LayoutRowFourFocusCenterTop20!!
        }
        _LayoutRowFourFocusCenterTop20 = ImageVector.Builder(
            name = "LayoutRowFourFocusCenterTop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8f)
                close()
                moveToRelative(2f, 3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(12f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, 4f)
                horizontalLineTo(4f)
                verticalLineToRelative(2.5f)
                horizontalLineToRelative(12f)
                verticalLineTo(10f)
                close()
                moveTo(4f, 14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-0.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _LayoutRowFourFocusCenterTop20!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowFourFocusCenterTop20: ImageVector? = null
