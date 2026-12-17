package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Toilet20: ImageVector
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
                moveTo(16.5f, 1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -1.42f)
                lineToRelative(1.28f, -2.8f)
                arcToRelative(6f, 6f, 0f, false, true, -2.33f, -4.02f)
                arcTo(2f, 2f, 0f, false, true, 5f, 6f)
                horizontalLineToRelative(8f)
                verticalLineTo(2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(2f)
                close()
                moveTo(15f, 12.31f)
                arcToRelative(5.99f, 5.99f, 0f, false, true, -7.77f, 2.01f)
                lineTo(6f, 17f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-3.69f)
                close()
                moveTo(13.5f, 10f)
                horizontalLineTo(5.1f)
                arcToRelative(5f, 5f, 0f, false, false, 9.55f, 0.85f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13.5f, 10f)
                close()
                moveToRelative(1f, -8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(5f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(8.05f)
                arcToRelative(2.51f, 2.51f, 0f, false, true, -0.05f, -0.5f)
                verticalLineTo(7f)
                horizontalLineTo(5f)
                close()
            }
        }.build()
        return _Toilet20!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet20: ImageVector? = null
