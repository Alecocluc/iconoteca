package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrow16: ImageVector
    get() {
        if (_LocationArrow16 != null) {
            return _LocationArrow16!!
        }
        _LocationArrow16 = ImageVector.Builder(
            name = "LocationArrow16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.64f, 2.07f)
                arcToRelative(1f, 1f, 0f, false, true, 1.29f, 1.3f)
                lineToRelative(-3.85f, 9.99f)
                arcToRelative(1f, 1f, 0f, false, true, -1.9f, -0.1f)
                lineTo(7.12f, 9.23f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, -0.36f)
                lineTo(2.74f, 7.82f)
                arcToRelative(1f, 1f, 0f, false, true, -0.1f, -1.9f)
                lineToRelative(10f, -3.85f)
                close()
            }
        }.build()
        return _LocationArrow16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow16: ImageVector? = null
