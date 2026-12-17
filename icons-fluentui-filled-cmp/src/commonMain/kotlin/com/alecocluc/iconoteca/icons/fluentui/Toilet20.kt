package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Toilet20: ImageVector
    get() {
        if (_Toilet20 != null) {
            return _Toilet20!!
        }
        _Toilet20 = ImageVector.Builder(
            name = "Toilet20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.91f, -1.42f)
                lineToRelative(0.86f, -1.87f)
                arcTo(6.97f, 6.97f, 0f, false, false, 16f, 12.6f)
                verticalLineTo(16f)
                close()
                moveToRelative(-2.83f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 2.08f, 1.9f)
                arcTo(6f, 6f, 0f, false, true, 4.09f, 10f)
                horizontalLineToRelative(9.08f)
                close()
                moveToRelative(3.33f, -9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(9f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1f)
                close()
                moveTo(13f, 9f)
                horizontalLineTo(4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                horizontalLineTo(13f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _Toilet20!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet20: ImageVector? = null
