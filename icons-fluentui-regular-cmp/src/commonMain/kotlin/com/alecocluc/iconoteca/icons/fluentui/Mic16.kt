package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mic16: ImageVector
    get() {
        if (_Mic16 != null) {
            return _Mic16!!
        }
        _Mic16 = ImageVector.Builder(
            name = "Mic16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineTo(8f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineTo(4.5f)
                close()
                moveTo(8f, 3f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(8f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                verticalLineTo(4.5f)
                curveTo(9.5f, 3.67f, 8.83f, 3f, 8f, 3f)
                close()
                moveTo(4f, 7.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4f, 4.47f)
                verticalLineToRelative(1.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1.03f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3.5f, 8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _Mic16!!
    }

@Suppress("ObjectPropertyName")
private var _Mic16: ImageVector? = null
