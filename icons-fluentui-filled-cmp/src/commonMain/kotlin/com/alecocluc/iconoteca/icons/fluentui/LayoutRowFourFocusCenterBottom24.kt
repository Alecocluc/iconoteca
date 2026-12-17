package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayoutRowFourFocusCenterBottom24: ImageVector
    get() {
        if (_LayoutRowFourFocusCenterBottom24 != null) {
            return _LayoutRowFourFocusCenterBottom24!!
        }
        _LayoutRowFourFocusCenterBottom24 = ImageVector.Builder(
            name = "LayoutRowFourFocusCenterBottom24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 21f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(21f, 4.45f, 19.54f, 3f, 17.75f, 3f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineToRelative(11.5f)
                curveTo(3f, 19.55f, 4.46f, 21f, 6.25f, 21f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(1.75f, -3.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(1.25f)
                close()
                moveToRelative(0f, -5.75f)
                horizontalLineToRelative(-15f)
                verticalLineTo(9f)
                horizontalLineToRelative(15f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(-15f, -5.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-15f)
                verticalLineTo(6.25f)
                close()
            }
        }.build()
        return _LayoutRowFourFocusCenterBottom24!!
    }

@Suppress("ObjectPropertyName")
private var _LayoutRowFourFocusCenterBottom24: ImageVector? = null
