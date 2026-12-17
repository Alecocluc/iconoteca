package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Tent20: ImageVector
    get() {
        if (_Tent20 != null) {
            return _Tent20!!
        }
        _Tent20 = ImageVector.Builder(
            name = "Tent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.4f, 2.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.77f, 0f)
                arcToRelative(20.89f, 20.89f, 0f, false, true, -4.91f, 3.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.25f, 0.36f)
                lineTo(3.37f, 15f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, 0.01f)
                horizontalLineToRelative(6.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.1f, -0.01f)
                horizontalLineToRelative(3.96f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.84f)
                lineToRelative(-1.1f, -7.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.24f, -0.36f)
                arcToRelative(20.89f, 20.89f, 0f, false, true, -4.92f, -3.9f)
                close()
                moveTo(7.51f, 15f)
                curveToRelative(0.84f, -1.22f, 1.7f, -2.79f, 2.49f, -5.26f)
                curveToRelative(0.7f, 2.23f, 1.5f, 3.78f, 2.49f, 5.26f)
                horizontalLineTo(7.5f)
                close()
            }
        }.build()
        return _Tent20!!
    }

@Suppress("ObjectPropertyName")
private var _Tent20: ImageVector? = null
