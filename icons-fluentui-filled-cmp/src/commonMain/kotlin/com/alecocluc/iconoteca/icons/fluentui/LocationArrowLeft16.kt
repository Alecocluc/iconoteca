package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrowLeft16: ImageVector
    get() {
        if (_LocationArrowLeft16 != null) {
            return _LocationArrowLeft16!!
        }
        _LocationArrowLeft16 = ImageVector.Builder(
            name = "LocationArrowLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7f)
                curveToRelative(0f, 2.88f, -3.1f, 6.01f, -4.84f, 7.54f)
                curveToRelative(-0.67f, 0.6f, -1.65f, 0.6f, -2.32f, 0f)
                curveTo(5.1f, 13.01f, 2f, 9.88f, 2f, 7f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                close()
                moveTo(7.85f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(6.71f, 7f)
                horizontalLineToRelative(3.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6.7f)
                lineToRelative(1.15f, -1.15f)
                close()
            }
        }.build()
        return _LocationArrowLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrowLeft16: ImageVector? = null
