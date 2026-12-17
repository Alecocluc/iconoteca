package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationOff28: ImageVector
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
                moveToRelative(4.27f, 5.33f)
                arcToRelative(9f, 9f, 0f, false, false, 1.15f, 11.31f)
                lineToRelative(5.5f, 5.29f)
                curveToRelative(0.48f, 0.46f, 1.24f, 0.46f, 1.73f, 0f)
                lineToRelative(4.19f, -4.03f)
                lineToRelative(-3.43f, -3.43f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -5.82f, -5.82f)
                lineTo(6.49f, 7.55f)
                close()
                moveToRelative(0.97f, -3.27f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 14.76f, 14.75f)
                lineToRelative(-1.07f, -1.07f)
                arcTo(9f, 9f, 0f, false, false, 8.53f, 5.36f)
                lineTo(7.46f, 4.27f)
                close()
                moveToRelative(3.57f, 7.8f)
                arcToRelative(3f, 3f, 0f, false, false, 3.38f, 3.39f)
                lineToRelative(-3.38f, -3.38f)
                close()
                moveTo(14f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.9f, 6.73f)
                lineTo(16.8f, 13.6f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, -3.9f, -3.89f)
                lineTo(11.78f, 8.6f)
                arcTo(4.48f, 4.48f, 0f, false, true, 14f, 8f)
                close()
            }
        }.build()
        return _LocationOff28!!
    }

@Suppress("ObjectPropertyName")
private var _LocationOff28: ImageVector? = null
