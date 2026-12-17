package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Glasses28: ImageVector
    get() {
        if (_Glasses28 != null) {
            return _Glasses28!!
        }
        _Glasses28 = ImageVector.Builder(
            name = "Glasses28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.32f, 7.5f)
                curveToRelative(-0.33f, 0f, -0.64f, 0.13f, -0.88f, 0.36f)
                lineTo(5.77f, 10.5f)
                horizontalLineToRelative(4.48f)
                curveToRelative(1.35f, 0f, 2.47f, 0.97f, 2.7f, 2.25f)
                horizontalLineToRelative(2.1f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.7f, -2.25f)
                horizontalLineToRelative(4.48f)
                lineToRelative(-2.67f, -2.64f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.88f, -0.36f)
                horizontalLineToRelative(-1.43f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(1.43f)
                curveToRelative(0.72f, 0f, 1.42f, 0.28f, 1.93f, 0.8f)
                lineToRelative(4.42f, 4.35f)
                lineToRelative(0.3f, 0.3f)
                lineToRelative(0.02f, 0.02f)
                curveToRelative(0.4f, 0.48f, 0.65f, 1.1f, 0.65f, 1.78f)
                verticalLineToRelative(4f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 21f)
                horizontalLineToRelative(-3.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 15f, 17.25f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(3f)
                arcTo(3.75f, 3.75f, 0f, false, true, 9.25f, 21f)
                horizontalLineToRelative(-3.5f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 17.25f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.68f, 0.25f, -1.3f, 0.66f, -1.78f)
                lineToRelative(0.02f, -0.03f)
                curveToRelative(0.09f, -0.1f, 0.18f, -0.2f, 0.29f, -0.28f)
                lineToRelative(4.42f, -4.37f)
                curveTo(7.9f, 6.3f, 8.59f, 6f, 9.32f, 6f)
                horizontalLineToRelative(1.43f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(9.32f)
                close()
            }
        }.build()
        return _Glasses28!!
    }

@Suppress("ObjectPropertyName")
private var _Glasses28: ImageVector? = null
