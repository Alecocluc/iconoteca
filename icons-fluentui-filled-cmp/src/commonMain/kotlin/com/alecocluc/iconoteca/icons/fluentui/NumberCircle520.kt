package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NumberCircle520: ImageVector
    get() {
        if (_NumberCircle520 != null) {
            return _NumberCircle520!!
        }
        _NumberCircle520 = ImageVector.Builder(
            name = "NumberCircle520",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(6.8f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.45f)
                lineTo(8f, 9.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.51f, 0.55f)
                horizontalLineToRelative(0.07f)
                arcToRelative(37.82f, 37.82f, 0f, false, true, 1.8f, 0.02f)
                arcToRelative(1.87f, 1.87f, 0f, true, true, -1.93f, 2.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.9f, 0.44f)
                arcToRelative(2.87f, 2.87f, 0f, true, false, 2.98f, -4.13f)
                arcToRelative(10.91f, 10.91f, 0f, false, false, -1.47f, -0.04f)
                lineTo(9.25f, 7f)
                horizontalLineTo(12f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(8.8f)
                close()
            }
        }.build()
        return _NumberCircle520!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle520: ImageVector? = null
