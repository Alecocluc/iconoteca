package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrow20: ImageVector
    get() {
        if (_LocationArrow20 != null) {
            return _LocationArrow20!!
        }
        _LocationArrow20 = ImageVector.Builder(
            name = "LocationArrow20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.64f, 2.07f)
                arcToRelative(1f, 1f, 0f, false, true, 1.29f, 1.3f)
                lineToRelative(-5.38f, 13.99f)
                arcToRelative(1f, 1f, 0f, false, true, -1.9f, -0.1f)
                lineToRelative(-1.58f, -5.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.35f, -0.35f)
                lineTo(2.74f, 9.35f)
                arcToRelative(1f, 1f, 0f, false, true, -0.1f, -1.9f)
                lineToRelative(14f, -5.38f)
                close()
            }
        }.build()
        return _LocationArrow20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow20: ImageVector? = null
