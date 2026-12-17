package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowPlay20: ImageVector
    get() {
        if (_WindowPlay20 != null) {
            return _WindowPlay20!!
        }
        _WindowPlay20 = ImageVector.Builder(
            name = "WindowPlay20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14.5f, 3f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 3f, 5.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(14f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(0f, 4.1f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                verticalLineToRelative(7.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 5.5f, 17f)
                horizontalLineToRelative(4.1f)
                arcTo(5.5f, 5.5f, 0f, false, true, 17f, 9.6f)
                close()
                moveToRelative(2f, 4.9f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.29f, -0.44f)
                lineToRelative(-2.97f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.74f, 0.44f)
                verticalLineToRelative(3.3f)
                curveToRelative(0f, 0.38f, 0.41f, 0.62f, 0.74f, 0.44f)
                lineToRelative(2.97f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.88f)
                close()
            }
        }.build()
        return _WindowPlay20!!
    }

@Suppress("ObjectPropertyName")
private var _WindowPlay20: ImageVector? = null
