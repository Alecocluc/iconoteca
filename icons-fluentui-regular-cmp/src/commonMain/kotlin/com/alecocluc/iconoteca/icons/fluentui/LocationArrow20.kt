package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationArrow20: ImageVector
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
                moveTo(17.93f, 3.36f)
                arcToRelative(1f, 1f, 0f, false, false, -1.3f, -1.3f)
                lineTo(2.65f, 7.47f)
                arcToRelative(1f, 1f, 0f, false, false, 0.1f, 1.9f)
                lineToRelative(5.98f, 1.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.35f)
                lineToRelative(1.58f, 5.97f)
                arcToRelative(1f, 1f, 0f, false, false, 1.9f, 0.1f)
                lineToRelative(5.38f, -13.99f)
                close()
                moveTo(17f, 3f)
                lineTo(11.6f, 17f)
                lineToRelative(-1.57f, -5.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.07f, -1.07f)
                lineTo(3f, 8.39f)
                lineTo(17f, 3f)
                close()
            }
        }.build()
        return _LocationArrow20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow20: ImageVector? = null
