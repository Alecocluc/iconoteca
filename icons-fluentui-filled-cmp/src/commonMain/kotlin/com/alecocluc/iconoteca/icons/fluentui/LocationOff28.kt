package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationOff28: ImageVector
    get() {
        if (_LocationOff28 != null) {
            return _LocationOff28!!
        }
        _LocationOff28 = ImageVector.Builder(
            name = "LocationOff28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(22.5f, 22.5f)
                lineToRelative(0.05f, 0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.11f, 1f)
                lineToRelative(-4.6f, -4.6f)
                lineToRelative(-4.21f, 4.05f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.82f, 0f)
                lineToRelative(-5.5f, -5.3f)
                horizontalLineToRelative(-0.01f)
                arcTo(10.5f, 10.5f, 0f, false, true, 5.4f, 6.46f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(5.24f, 2.06f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 14.76f, 14.75f)
                lineToRelative(-4.68f, -4.67f)
                arcTo(3.98f, 3.98f, 0f, false, false, 14f, 8.5f)
                curveToRelative(-0.67f, 0f, -1.3f, 0.17f, -1.86f, 0.46f)
                lineTo(7.46f, 4.28f)
                close()
                moveToRelative(2.74f, 6.98f)
                arcToRelative(4f, 4f, 0f, false, false, 5.04f, 5.04f)
                lineToRelative(-5.04f, -5.04f)
                close()
            }
        }.build()
        return _LocationOff28!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff28: ImageVector? = null
