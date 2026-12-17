package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationArrow12: ImageVector
    get() {
        if (_LocationArrow12 != null) {
            return _LocationArrow12!!
        }
        _LocationArrow12 = ImageVector.Builder(
            name = "LocationArrow12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.93f, 2.36f)
                arcToRelative(1f, 1f, 0f, false, false, -1.3f, -1.3f)
                lineTo(1.65f, 4.15f)
                arcToRelative(1f, 1f, 0f, false, false, 0.1f, 1.9f)
                lineToRelative(3.06f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.36f)
                lineToRelative(0.8f, 3.05f)
                arcToRelative(1f, 1f, 0f, false, false, 1.9f, 0.1f)
                lineToRelative(3.08f, -7.99f)
                close()
                moveTo(10f, 2f)
                lineToRelative(-3.08f, 8f)
                lineToRelative(-0.8f, -3.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.07f, -1.07f)
                lineTo(2f, 5.08f)
                lineTo(10f, 2f)
                close()
            }
        }.build()
        return _LocationArrow12!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow12: ImageVector? = null
