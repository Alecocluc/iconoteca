package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Guest16: ImageVector
    get() {
        if (_Guest16 != null) {
            return _Guest16!!
        }
        _Guest16 = ImageVector.Builder(
            name = "Guest16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 2.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-7f)
                curveTo(3.67f, 1f, 3f, 1.67f, 3f, 2.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-11f)
                close()
                moveToRelative(-6.5f, 1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveTo(6f, 7f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(-0.3f, 3f)
                horizontalLineToRelative(4.6f)
                curveToRelative(0.34f, 0f, 0.7f, 0.24f, 0.73f, 0.66f)
                arcToRelative(2f, 2f, 0f, false, true, -0.46f, 1.45f)
                curveTo(10.1f, 12.65f, 9.3f, 13f, 8f, 13f)
                curveToRelative(-1.3f, 0f, -2.1f, -0.35f, -2.57f, -0.89f)
                arcToRelative(2f, 2f, 0f, false, true, -0.46f, -1.45f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, 0.73f, -0.66f)
                close()
            }
        }.build()
        return _Guest16!!
    }

@Suppress("ObjectPropertyName")
private var _Guest16: ImageVector? = null
