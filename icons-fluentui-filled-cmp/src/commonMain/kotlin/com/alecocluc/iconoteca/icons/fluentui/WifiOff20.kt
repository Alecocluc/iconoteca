package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WifiOff20: ImageVector
    get() {
        if (_WifiOff20 != null) {
            return _WifiOff20!!
        }
        _WifiOff20 = ImageVector.Builder(
            name = "WifiOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(2.89f, 2.89f)
                arcTo(9.5f, 9.5f, 0f, false, false, 2.24f, 8.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.23f, 0.86f)
                arcTo(7.97f, 7.97f, 0f, false, true, 6.2f, 7.27f)
                lineToRelative(0.96f, 0.96f)
                arcTo(6.44f, 6.44f, 0f, false, false, 4.3f, 11.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.34f, 0.67f)
                arcToRelative(4.9f, 4.9f, 0f, false, true, 2.68f, -2.4f)
                lineToRelative(1.28f, 1.28f)
                arcToRelative(4.11f, 4.11f, 0f, false, false, -3.34f, 2.46f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.38f, 0.6f)
                arcToRelative(2.63f, 2.63f, 0f, false, true, 3.92f, -1.1f)
                lineToRelative(5.17f, 5.17f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(8.09f, 7.03f)
                arcToRelative(4.92f, 4.92f, 0f, false, true, 3.08f, 2.54f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.33f, -0.69f)
                arcTo(6.43f, 6.43f, 0f, false, false, 9.7f, 7.57f)
                lineToRelative(1.68f, 1.68f)
                close()
                moveTo(8.55f, 6.43f)
                arcToRelative(7.96f, 7.96f, 0f, false, true, 8.06f, 3.33f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.23f, -0.85f)
                arcTo(9.47f, 9.47f, 0f, false, false, 7.31f, 5.19f)
                lineToRelative(1.24f, 1.24f)
                close()
                moveToRelative(2.37f, 9.2f)
                arcToRelative(1.24f, 1.24f, 0f, true, false, -1.76f, -1.75f)
                arcToRelative(1.24f, 1.24f, 0f, false, false, 1.76f, 1.76f)
                close()
            }
        }.build()
        return _WifiOff20!!
    }

@Suppress("ObjectPropertyName")
private var _WifiOff20: ImageVector? = null
