package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutColumnFourFocusLeft24: ImageVector
    get() {
        if (_LayoutColumnFourFocusLeft24 != null) {
            return _LayoutColumnFourFocusLeft24!!
        }
        _LayoutColumnFourFocusLeft24 = ImageVector.Builder(
            name = "LayoutColumnFourFocusLeft24",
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
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(8f, 19.5f)
                verticalLineToRelative(-15f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(15f)
                horizontalLineTo(8f)
                close()
                moveToRelative(4.5f, 0f)
                verticalLineToRelative(-15f)
                horizontalLineTo(15f)
                verticalLineToRelative(15f)
                horizontalLineToRelative(-2.5f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(-15f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(16.5f)
                close()
            }
        }.build()
        return _LayoutColumnFourFocusLeft24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutColumnFourFocusLeft24: ImageVector? = null
