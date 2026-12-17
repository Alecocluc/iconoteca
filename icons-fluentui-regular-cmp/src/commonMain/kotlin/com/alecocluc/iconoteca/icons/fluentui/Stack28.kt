package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Stack28: ImageVector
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
                moveTo(4.75f, 4f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(8.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 18f)
                horizontalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 20f, 15.25f)
                verticalLineToRelative(-8.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(3.5f, 6.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(12.5f)
                curveToRelative(0.7f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(4.75f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineToRelative(-8.5f)
                close()
                moveTo(5.3f, 19.5f)
                curveToRelative(0.46f, 0.89f, 1.39f, 1.5f, 2.45f, 1.5f)
                horizontalLineToRelative(9.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 23f, 15.25f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1.07f, -0.6f, -2f, -1.5f, -2.45f)
                verticalLineToRelative(7.95f)
                curveToRelative(0f, 2.35f, -1.9f, 4.25f, -4.25f, 4.25f)
                horizontalLineTo(5.3f)
                close()
                moveToRelative(5.46f, 4.5f)
                curveToRelative(-1.07f, 0f, -2f, -0.61f, -2.45f, -1.5f)
                horizontalLineToRelative(8.95f)
                curveToRelative(4f, 0f, 7.25f, -3.25f, 7.25f, -7.25f)
                verticalLineTo(10.3f)
                curveToRelative(0.89f, 0.46f, 1.5f, 1.38f, 1.5f, 2.45f)
                verticalLineToRelative(2.5f)
                arcTo(8.75f, 8.75f, 0f, false, true, 17.26f, 24f)
                horizontalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _Stack28!!
    }

@Suppress("ObjectPropertyName")
private var _Stack28: ImageVector? = null
