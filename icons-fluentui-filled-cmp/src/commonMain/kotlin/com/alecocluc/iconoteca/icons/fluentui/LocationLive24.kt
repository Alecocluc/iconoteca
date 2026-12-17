package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationLive24: ImageVector
    get() {
        if (_LocationLive24 != null) {
            return _LocationLive24!!
        }
        _LocationLive24 = ImageVector.Builder(
            name = "LocationLive24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.8f, -0.7f)
                arcTo(12f, 12f, 0f, false, true, 20.97f, 13.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                arcTo(10.5f, 10.5f, 0f, false, false, 9.7f, 3.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, -0.8f)
                close()
                moveTo(7.6f, 21.39f)
                lineToRelative(0.39f, 0.38f)
                curveToRelative(0.29f, 0.3f, 0.76f, 0.3f, 1.05f, 0f)
                lineToRelative(1.35f, -1.33f)
                lineToRelative(2.01f, -2f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -7.77f, 0f)
                arcToRelative(1162.27f, 1162.27f, 0f, false, false, 2.97f, 2.95f)
                close()
                moveToRelative(0.91f, -5.64f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveTo(9.82f, 5.5f)
                arcTo(0.75f, 0.75f, 0f, true, false, 9.68f, 7f)
                arcTo(6.99f, 6.99f, 0f, false, true, 16f, 13.3f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, -0.13f)
                arcTo(8.49f, 8.49f, 0f, false, false, 9.82f, 5.5f)
                close()
            }
        }.build()
        return _LocationLive24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationLive24: ImageVector? = null
