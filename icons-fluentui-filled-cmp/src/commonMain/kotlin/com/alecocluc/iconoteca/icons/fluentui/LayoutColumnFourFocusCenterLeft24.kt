package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnFourFocusCenterLeft24: ImageVector
    get() {
        if (_LayoutColumnFourFocusCenterLeft24 != null) {
            return _LayoutColumnFourFocusCenterLeft24!!
        }
        _LayoutColumnFourFocusCenterLeft24 = ImageVector.Builder(
            name = "LayoutColumnFourFocusCenterLeft24",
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
                moveToRelative(5.75f, 0f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-15f)
                horizontalLineToRelative(-3f)
                close()
                moveToRelative(5.75f, 15f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(16.5f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(1.25f)
                close()
            }
        }.build()
        return _LayoutColumnFourFocusCenterLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFourFocusCenterLeft24: ImageVector? = null
