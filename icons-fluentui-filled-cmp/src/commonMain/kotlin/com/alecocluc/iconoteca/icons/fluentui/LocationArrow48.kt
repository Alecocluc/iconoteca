package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationArrow48: ImageVector
    get() {
        if (_LocationArrow48 != null) {
            return _LocationArrow48!!
        }
        _LocationArrow48 = ImageVector.Builder(
            name = "LocationArrow48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.6f, 4.17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.23f, 3.23f)
                lineToRelative(-13.46f, 35f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.75f, -0.26f)
                lineTo(21.69f, 27.2f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -0.9f, -0.89f)
                lineTo(5.87f, 22.38f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.26f, -4.75f)
                lineToRelative(35f, -13.46f)
                close()
            }
        }.build()
        return _LocationArrow48!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow48: ImageVector? = null
