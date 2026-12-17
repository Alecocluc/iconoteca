package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CodeVb16: ImageVector
    get() {
        if (_CodeVb16 != null) {
            return _CodeVb16!!
        }
        _CodeVb16 = ImageVector.Builder(
            name = "CodeVb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.18f, 3.82f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.03f, 0.93f)
                lineToRelative(-2.5f, 7f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -0.71f, 0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, -0.5f)
                lineToRelative(-2.5f, -7f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 0.2f, -0.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.2f, 0.3f)
                lineTo(5f, 9.27f)
                lineToRelative(1.8f, -5.02f)
                curveToRelative(0.06f, -0.19f, 0.2f, -0.34f, 0.38f, -0.43f)
                close()
                moveToRelative(6.47f, 4.05f)
                arcTo(2.5f, 2.5f, 0f, false, true, 12f, 12.25f)
                horizontalLineTo(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                horizontalLineToRelative(2.26f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, 2.43f, 3.06f)
                curveToRelative(-0.1f, 0.4f, -0.28f, 0.76f, -0.54f, 1.06f)
                close()
                moveToRelative(-3.4f, -2.62f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.26f, 0f, 0.52f, -0.1f, 0.7f, -0.3f)
                arcToRelative(1f, 1f, 0f, false, false, -0.7f, -1.7f)
                horizontalLineToRelative(-1.5f)
                close()
                moveToRelative(0f, 5.5f)
                horizontalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                horizontalLineToRelative(-1.75f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _CodeVb16!!
    }

@Suppress("ObjectPropertyName")
private var _CodeVb16: ImageVector? = null
