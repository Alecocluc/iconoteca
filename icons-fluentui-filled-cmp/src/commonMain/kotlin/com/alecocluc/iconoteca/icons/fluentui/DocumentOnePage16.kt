package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentOnePage16: ImageVector
    get() {
        if (_DocumentOnePage16 != null) {
            return _DocumentOnePage16!!
        }
        _DocumentOnePage16 = ImageVector.Builder(
            name = "DocumentOnePage16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 1f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5f)
                close()
                moveToRelative(4.59f, 4f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.09f, 1f)
                close()
                moveTo(10f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.5f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -1f)
                horizontalLineTo(9.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(0f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.41f, 0.48f)
                lineTo(9.5f, 12f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.09f, -0.99f)
                horizontalLineTo(9.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
            }
        }.build()
        return _DocumentOnePage16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentOnePage16: ImageVector? = null
