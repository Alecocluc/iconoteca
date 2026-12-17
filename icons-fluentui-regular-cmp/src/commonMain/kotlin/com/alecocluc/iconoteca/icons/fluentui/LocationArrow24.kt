package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationArrow24: ImageVector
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
                moveTo(19.96f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.94f, 1.94f)
                lineToRelative(-6.54f, 17f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.85f, -0.16f)
                lineToRelative(-1.85f, -7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.53f, -0.54f)
                lineToRelative(-7.01f, -1.85f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.16f, -2.85f)
                lineToRelative(17f, -6.54f)
                close()
                moveToRelative(0.54f, 1.4f)
                lineToRelative(-17f, 6.54f)
                lineToRelative(7.01f, 1.85f)
                curveToRelative(0.79f, 0.2f, 1.4f, 0.81f, 1.6f, 1.6f)
                lineToRelative(1.85f, 7.01f)
                lineToRelative(6.54f, -17f)
                close()
            }
        }.build()
        return _LocationArrow24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow24: ImageVector? = null
