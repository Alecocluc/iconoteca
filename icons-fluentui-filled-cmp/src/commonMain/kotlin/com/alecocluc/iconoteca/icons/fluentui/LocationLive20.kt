package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationLive20: ImageVector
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
                moveTo(6.04f, 16.4f)
                lineToRelative(1.1f, 1.1f)
                curveToRelative(0.2f, 0.2f, 0.52f, 0.2f, 0.71f, 0f)
                lineTo(9f, 16.37f)
                lineToRelative(1.7f, -1.69f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -6.37f, 0f)
                lineToRelative(1.72f, 1.72f)
                close()
                moveToRelative(1.46f, -3.78f)
                arcToRelative(1.13f, 1.13f, 0f, true, true, 0f, -2.25f)
                arcToRelative(1.13f, 1.13f, 0f, false, true, 0f, 2.25f)
                close()
            }
        }.build()
        return _LocationLive20!!
    }

@Suppress("ObjectPropertyName")
private var _LocationLive20: ImageVector? = null
