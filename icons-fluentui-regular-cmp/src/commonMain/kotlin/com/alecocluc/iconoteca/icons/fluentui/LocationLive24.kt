package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationLive24: ImageVector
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
                moveTo(9.8f, 2.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 9.78f, 9.77f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.5f, -0.1f)
                arcTo(12f, 12f, 0f, false, false, 9.8f, 2.03f)
                close()
                moveToRelative(-1.3f, 13.6f)
                arcToRelative(1.13f, 1.13f, 0f, true, false, 0f, -2.26f)
                arcToRelative(1.13f, 1.13f, 0f, false, false, 0f, 2.25f)
                close()
                moveToRelative(-0.52f, 6.14f)
                lineToRelative(-0.4f, -0.38f)
                arcToRelative(4307.72f, 4307.72f, 0f, false, true, -2.96f, -2.96f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 7.77f, 0f)
                lineToRelative(-2.01f, 2f)
                lineToRelative(-1.35f, 1.34f)
                curveToRelative(-0.29f, 0.3f, -0.76f, 0.3f, -1.05f, 0f)
                close()
                moveToRelative(-2.3f, -10.05f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.65f)
                lineToRelative(2.04f, 2.03f)
                lineToRelative(0.78f, 0.78f)
                lineToRelative(0.82f, -0.8f)
                lineToRelative(2.01f, -2f)
                arcToRelative(4f, 4f, 0f, true, false, -5.65f, -5.66f)
                close()
                moveTo(9.82f, 5.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 9.68f, 7f)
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
