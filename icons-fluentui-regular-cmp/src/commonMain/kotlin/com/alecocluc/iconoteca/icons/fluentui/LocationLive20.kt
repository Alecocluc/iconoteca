package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationLive20: ImageVector
    get() {
        if (_LocationLive20 != null) {
            return _LocationLive20!!
        }
        _LocationLive20 = ImageVector.Builder(
            name = "LocationLive20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.53f, 3.01f)
                lineTo(9f, 3f)
                arcToRelative(7f, 7f, 0f, false, true, 6.98f, 7.47f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0.07f)
                lineTo(17f, 10f)
                arcTo(8f, 8f, 0f, false, false, 8.46f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.07f, 1f)
                close()
                moveTo(8f, 4.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.52f, -0.47f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 5.97f, 5.97f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0.04f)
                arcTo(5.25f, 5.25f, 0f, false, false, 8.49f, 5.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 8f, 4.98f)
                close()
                moveToRelative(-0.5f, 7.64f)
                arcToRelative(1.13f, 1.13f, 0f, true, false, 0f, -2.25f)
                arcToRelative(1.13f, 1.13f, 0f, false, false, 0f, 2.25f)
                close()
                moveToRelative(-3.18f, 2.06f)
                lineToRelative(2.83f, 2.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0f)
                lineToRelative(2.83f, -2.83f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -6.36f, 0f)
                close()
                moveToRelative(0.7f, -0.7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 4.95f, 0f)
                lineTo(7.5f, 16.44f)
                lineToRelative(-2.47f, -2.48f)
                close()
            }
        }.build()
        return _LocationLive20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationLive20: ImageVector? = null
