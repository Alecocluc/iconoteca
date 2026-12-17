package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SmartwatchDot20: ImageVector
    get() {
        if (_SmartwatchDot20 != null) {
            return _SmartwatchDot20!!
        }
        _SmartwatchDot20 = ImageVector.Builder(
            name = "SmartwatchDot20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 2.68f)
                arcTo(2f, 2f, 0f, false, false, 12f, 2f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.17f)
                arcTo(3f, 3f, 0f, false, true, 7f, 4f)
                horizontalLineToRelative(6.04f)
                curveToRelative(0.06f, -0.48f, 0.23f, -0.92f, 0.47f, -1.32f)
                close()
                moveTo(13.05f, 5f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                verticalLineToRelative(-0.34f)
                arcTo(3.5f, 3.5f, 0f, false, true, 13.04f, 5f)
                close()
                moveTo(7f, 16f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, -0.17f)
                verticalLineTo(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-0.17f)
                arcToRelative(3f, 3f, 0f, false, true, -1f, 0.17f)
                horizontalLineTo(7f)
                close()
                moveTo(19f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
            }
        }.build()
        return _SmartwatchDot20!!
    }

@Suppress("ObjectPropertyName")
private var _SmartwatchDot20: ImageVector? = null
