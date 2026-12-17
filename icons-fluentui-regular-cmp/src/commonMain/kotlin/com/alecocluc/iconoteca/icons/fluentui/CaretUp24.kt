package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CaretUp24: ImageVector
    get() {
        if (_CaretUp24 != null) {
            return _CaretUp24!!
        }
        _CaretUp24 = ImageVector.Builder(
            name = "CaretUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.16f, 14.9f)
                curveToRelative(-0.7f, 0.82f, -0.13f, 2.08f, 0.94f, 2.08f)
                horizontalLineToRelative(11.8f)
                curveToRelative(1.07f, 0f, 1.65f, -1.26f, 0.94f, -2.07f)
                lineTo(13.32f, 8.6f)
                curveToRelative(-0.7f, -0.8f, -1.94f, -0.8f, -2.64f, 0f)
                lineToRelative(-5.52f, 6.3f)
                close()
                moveToRelative(1.5f, 0.58f)
                lineToRelative(5.15f, -5.9f)
                curveToRelative(0.1f, -0.1f, 0.28f, -0.1f, 0.38f, 0f)
                lineToRelative(5.16f, 5.9f)
                horizontalLineTo(6.65f)
                close()
            }
        }.build()
        return _CaretUp24!!
    }

@Suppress("ObjectPropertyName")
private var _CaretUp24: ImageVector? = null
