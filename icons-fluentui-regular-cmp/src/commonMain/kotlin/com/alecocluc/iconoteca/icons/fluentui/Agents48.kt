package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Agents48: ImageVector
    get() {
        if (_Agents48 != null) {
            return _Agents48!!
        }
        _Agents48 = ImageVector.Builder(
            name = "Agents48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.98f, 8.5f)
                curveToRelative(-0.45f, 0f, -0.86f, 0.24f, -1.09f, 0.63f)
                lineTo(6.67f, 23.37f)
                curveToRelative(-0.23f, 0.4f, -0.23f, 0.87f, 0f, 1.25f)
                lineToRelative(7.92f, 13.73f)
                arcToRelative(2.3f, 2.3f, 0f, false, false, 4.2f, -0.52f)
                lineToRelative(8f, -28.34f)
                arcToRelative(4.8f, 4.8f, 0f, false, true, 8.78f, -1.1f)
                lineToRelative(7.93f, 13.73f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, 3.75f)
                lineToRelative(-8.23f, 14.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 32.02f, 42f)
                horizontalLineToRelative(-6.77f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                horizontalLineToRelative(6.77f)
                curveToRelative(0.45f, 0f, 0.86f, -0.24f, 1.08f, -0.63f)
                lineToRelative(8.23f, -14.24f)
                curveToRelative(0.22f, -0.4f, 0.22f, -0.87f, 0f, -1.25f)
                lineTo(33.41f, 9.64f)
                arcToRelative(2.3f, 2.3f, 0f, false, false, -4.2f, 0.52f)
                lineTo(21.2f, 38.51f)
                arcToRelative(4.8f, 4.8f, 0f, false, true, -8.77f, 1.1f)
                lineTo(4.5f, 25.87f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, -3.75f)
                lineToRelative(8.23f, -14.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 15.98f, 6f)
                horizontalLineToRelative(6.77f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-6.77f)
                close()
            }
        }.build()
        return _Agents48!!
    }

@Suppress("ObjectPropertyName")
private var _Agents48: ImageVector? = null
