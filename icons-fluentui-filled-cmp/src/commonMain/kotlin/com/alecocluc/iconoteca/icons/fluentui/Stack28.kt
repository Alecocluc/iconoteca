package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Stack28: ImageVector
    get() {
        if (_Stack28 != null) {
            return _Stack28!!
        }
        _Stack28 = ImageVector.Builder(
            name = "Stack28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 6.75f)
                verticalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 17.25f, 18f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 15.25f)
                verticalLineToRelative(-8.5f)
                close()
                moveTo(7.75f, 21f)
                curveToRelative(-1.06f, 0f, -1.99f, -0.61f, -2.45f, -1.5f)
                horizontalLineToRelative(11.95f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineTo(7.3f)
                curveToRelative(0.9f, 0.45f, 1.5f, 1.38f, 1.5f, 2.45f)
                verticalLineToRelative(5.5f)
                arcTo(5.75f, 5.75f, 0f, false, true, 17.25f, 21f)
                horizontalLineToRelative(-9.5f)
                close()
                moveToRelative(0.55f, 1.5f)
                curveToRelative(0.46f, 0.89f, 1.39f, 1.5f, 2.45f, 1.5f)
                horizontalLineToRelative(6.5f)
                arcTo(8.75f, 8.75f, 0f, false, false, 26f, 15.25f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -1.07f, -0.6f, -2f, -1.5f, -2.45f)
                verticalLineToRelative(4.95f)
                curveToRelative(0f, 4f, -3.24f, 7.25f, -7.25f, 7.25f)
                horizontalLineTo(8.3f)
                close()
            }
        }.build()
        return _Stack28!!
    }

@Suppress("ObjectPropertyName")
private var _Stack28: ImageVector? = null
