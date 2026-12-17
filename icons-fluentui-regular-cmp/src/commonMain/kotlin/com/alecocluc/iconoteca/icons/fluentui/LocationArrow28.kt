package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationArrow28: ImageVector
    get() {
        if (_LocationArrow28 != null) {
            return _LocationArrow28!!
        }
        _LocationArrow28 = ImageVector.Builder(
            name = "LocationArrow28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.9f, 4.04f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.94f, -1.94f)
                lineToRelative(-21f, 8.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.16f, 2.85f)
                lineToRelative(8.96f, 2.36f)
                curveToRelative(0.26f, 0.07f, 0.46f, 0.27f, 0.53f, 0.53f)
                lineToRelative(2.36f, 8.96f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.85f, 0.16f)
                lineToRelative(8.08f, -21f)
                close()
                moveToRelative(-1.4f, -0.54f)
                lineToRelative(-8.08f, 21f)
                lineToRelative(-2.36f, -8.96f)
                curveToRelative(-0.2f, -0.78f, -0.82f, -1.4f, -1.6f, -1.6f)
                lineTo(3.5f, 11.58f)
                lineToRelative(21f, -8.08f)
                close()
            }
        }.build()
        return _LocationArrow28!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrow28: ImageVector? = null
