package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrowRight20: ImageVector
    get() {
        if (_LocationArrowRight20 != null) {
            return _LocationArrowRight20!!
        }
        _LocationArrowRight20 = ImageVector.Builder(
            name = "LocationArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.95f, 13.96f)
                arcToRelative(7f, 7f, 0f, true, false, -9.9f, 0f)
                lineToRelative(1.52f, 1.5f)
                lineToRelative(2.04f, 1.98f)
                lineToRelative(0.14f, 0.12f)
                arcToRelative(2f, 2f, 0f, false, false, 2.64f, -0.12f)
                lineToRelative(2.43f, -2.37f)
                lineToRelative(1.13f, -1.12f)
                close()
                moveToRelative(-4.8f, -7.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.71f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.7f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(11.79f, 9f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(4.8f)
                lineToRelative(-1.65f, -1.65f)
                close()
            }
        }.build()
        return _LocationArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrowRight20: ImageVector? = null
