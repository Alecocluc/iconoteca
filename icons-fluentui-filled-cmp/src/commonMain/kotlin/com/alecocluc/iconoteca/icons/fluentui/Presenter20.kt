package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Presenter20: ImageVector
    get() {
        if (_Presenter20 != null) {
            return _Presenter20!!
        }
        _Presenter20 = ImageVector.Builder(
            name = "Presenter20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveTo(7f, 14.78f)
                verticalLineToRelative(1.72f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-1.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.36f)
                lineToRelative(3.7f, -3.56f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.34f, -0.86f)
                horizontalLineTo(3.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, 0.86f)
                lineToRelative(3.7f, 3.56f)
                curveToRelative(0.1f, 0.1f, 0.16f, 0.23f, 0.16f, 0.36f)
                close()
                moveTo(8.5f, 7f)
                curveTo(7.67f, 7f, 7f, 7.67f, 7f, 8.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Presenter20!!
    }

@Suppress("ObjectPropertyName")
private var _Presenter20: ImageVector? = null
