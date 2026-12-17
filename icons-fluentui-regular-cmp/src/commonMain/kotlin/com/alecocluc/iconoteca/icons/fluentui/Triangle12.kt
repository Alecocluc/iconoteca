package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Triangle12: ImageVector
    get() {
        if (_Triangle12 != null) {
            return _Triangle12!!
        }
        _Triangle12 = ImageVector.Builder(
            name = "Triangle12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.21f, 1.46f)
                arcToRelative(0.9f, 0.9f, 0f, false, true, 1.58f, 0f)
                lineToRelative(4.09f, 7.17f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, -0.79f, 1.37f)
                horizontalLineTo(1.91f)
                arcToRelative(0.92f, 0.92f, 0f, false, true, -0.79f, -1.37f)
                lineToRelative(4.1f, -7.17f)
                close()
                moveToRelative(0.79f, 0.66f)
                lineTo(2.08f, 8.98f)
                horizontalLineToRelative(7.84f)
                lineTo(6f, 2.12f)
                close()
            }
        }.build()
        return _Triangle12!!
    }

@Suppress("ObjectPropertyName")
private var _Triangle12: ImageVector? = null
