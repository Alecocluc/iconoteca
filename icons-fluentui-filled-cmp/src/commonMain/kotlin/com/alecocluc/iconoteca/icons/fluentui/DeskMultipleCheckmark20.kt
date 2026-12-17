package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeskMultipleCheckmark20: ImageVector
    get() {
        if (_DeskMultipleCheckmark20 != null) {
            return _DeskMultipleCheckmark20!!
        }
        _DeskMultipleCheckmark20 = ImageVector.Builder(
            name = "DeskMultipleCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 15f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(7f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5.52f)
                curveToRelative(0.34f, -0.04f, 0.68f, -0.1f, 1f, -0.19f)
                verticalLineToRelative(5.71f)
                close()
                moveToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-4.1f)
                curveToRelative(0.36f, -0.18f, 0.7f, -0.4f, 1f, -0.66f)
                verticalLineToRelative(4.76f)
                close()
                moveToRelative(-13.5f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(14.5f, 1f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(9.02f, 6f)
                curveToRelative(0.1f, 1.13f, 0.55f, 2.17f, 1.24f, 3f)
                horizontalLineTo(2f)
                verticalLineTo(8f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5.02f)
                close()
                moveToRelative(7.83f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(13.5f, 6.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(9.21f, 4f)
                curveToRelative(-0.1f, 0.32f, -0.16f, 0.66f, -0.19f, 1f)
                horizontalLineTo(4.27f)
                arcTo(2f, 2f, 0f, false, true, 6f, 4f)
                horizontalLineToRelative(3.2f)
                close()
            }
        }.build()
        return _DeskMultipleCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _DeskMultipleCheckmark20: ImageVector? = null
