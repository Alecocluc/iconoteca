package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationArrow48: ImageVector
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
                moveTo(43.83f, 7.4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.23f, -3.23f)
                lineToRelative(-35f, 13.46f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.26f, 4.75f)
                lineToRelative(14.94f, 3.93f)
                curveToRelative(0.43f, 0.12f, 0.77f, 0.46f, 0.89f, 0.9f)
                lineToRelative(3.93f, 14.93f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.75f, 0.26f)
                lineToRelative(13.46f, -35f)
                close()
                moveToRelative(-2.34f, -0.9f)
                lineToRelative(-13.46f, 35f)
                lineToRelative(-3.93f, -14.93f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -2.67f, -2.68f)
                lineTo(6.5f, 19.96f)
                lineToRelative(35f, -13.45f)
                close()
            }
        }.build()
        return _LocationArrow48!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow48: ImageVector? = null
