package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrowLeft20: ImageVector
    get() {
        if (_LocationArrowLeft20 != null) {
            return _LocationArrowLeft20!!
        }
        _LocationArrowLeft20 = ImageVector.Builder(
            name = "LocationArrowLeft20",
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
                moveToRelative(-5.1f, -7.6f)
                lineTo(8.21f, 8f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(8.2f)
                lineToRelative(1.65f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                close()
            }
        }.build()
        return _LocationArrowLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrowLeft20: ImageVector? = null
