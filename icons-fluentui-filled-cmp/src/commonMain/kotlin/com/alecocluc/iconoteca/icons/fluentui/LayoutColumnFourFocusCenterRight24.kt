package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnFourFocusCenterRight24: ImageVector
    get() {
        if (_LayoutColumnFourFocusCenterRight24 != null) {
            return _LayoutColumnFourFocusCenterRight24!!
        }
        _LayoutColumnFourFocusCenterRight24 = ImageVector.Builder(
            name = "LayoutColumnFourFocusCenterRight24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveTo(6.25f, 4.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(7.5f)
                verticalLineToRelative(-15f)
                horizontalLineTo(6.25f)
                close()
                moveToRelative(5.75f, 15f)
                verticalLineToRelative(-15f)
                horizontalLineTo(9f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(4.5f, 0f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(16.5f)
                verticalLineToRelative(15f)
                close()
            }
        }.build()
        return _LayoutColumnFourFocusCenterRight24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFourFocusCenterRight24: ImageVector? = null
