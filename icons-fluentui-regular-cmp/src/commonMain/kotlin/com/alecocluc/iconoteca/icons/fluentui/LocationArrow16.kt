package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationArrow16: ImageVector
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
                moveTo(13.93f, 3.36f)
                arcToRelative(1f, 1f, 0f, false, false, -1.3f, -1.3f)
                lineToRelative(-10f, 3.85f)
                arcToRelative(1f, 1f, 0f, false, false, 0.11f, 1.9f)
                lineToRelative(4.03f, 1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.36f)
                lineToRelative(1.06f, 4.03f)
                arcToRelative(1f, 1f, 0f, false, false, 1.9f, 0.1f)
                lineToRelative(3.85f, -10f)
                close()
                moveTo(13f, 3f)
                lineTo(9.15f, 13f)
                lineTo(8.1f, 8.98f)
                arcTo(1.5f, 1.5f, 0f, false, false, 7.02f, 7.9f)
                lineTo(3f, 6.85f)
                lineTo(13f, 3f)
                close()
            }
        }.build()
        return _LocationArrow16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow16: ImageVector? = null
