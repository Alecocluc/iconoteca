package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Key20: ImageVector
    get() {
        if (_Key20 != null) {
            return _Key20!!
        }
        _Key20 = ImageVector.Builder(
            name = "Key20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 7.5f)
                curveTo(7f, 4.42f, 9.42f, 2f, 12.5f, 2f)
                reflectiveCurveTo(18f, 4.42f, 18f, 7.5f)
                reflectiveCurveTo(15.58f, 13f, 12.5f, 13f)
                curveToRelative(-0.5f, 0f, -1f, -0.05f, -1.5f, -0.18f)
                verticalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(9f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 16.5f)
                verticalLineToRelative(-1.59f)
                curveToRelative(0f, -0.4f, 0.16f, -0.78f, 0.44f, -1.06f)
                lineToRelative(4.54f, -4.54f)
                curveToRelative(0.13f, -0.13f, 0.2f, -0.37f, 0.14f, -0.64f)
                arcTo(5.62f, 5.62f, 0f, false, true, 7f, 7.5f)
                close()
                moveTo(15f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _Key20!!
    }

@Suppress("ObjectPropertyName")
private var _Key20: ImageVector? = null
