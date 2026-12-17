package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrow24: ImageVector
    get() {
        if (_LocationArrow24 != null) {
            return _LocationArrow24!!
        }
        _LocationArrow24 = ImageVector.Builder(
            name = "LocationArrow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.9f, 4.04f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.94f, -1.94f)
                lineToRelative(-17f, 6.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.16f, 2.85f)
                lineToRelative(7f, 1.85f)
                curveToRelative(0.27f, 0.07f, 0.47f, 0.27f, 0.54f, 0.53f)
                lineToRelative(1.85f, 7.01f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.85f, 0.16f)
                lineToRelative(6.54f, -17f)
                close()
            }
        }.build()
        return _LocationArrow24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow24: ImageVector? = null
