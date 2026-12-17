package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AddStarburst16: ImageVector
    get() {
        if (_AddStarburst16 != null) {
            return _AddStarburst16!!
        }
        _AddStarburst16 = ImageVector.Builder(
            name = "AddStarburst16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFC470), 0.25f to Color(0xFFFF835C), 0.55f to Color(0xFFF24A9D), 0.81f to Color(0xFFB339F0), center = Offset(17.86f, 18.3f), radius = 34.9009f, tileMode = TileMode.Clamp),
            ) {
                moveTo(8.4f, 0.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.79f, 0f)
                lineTo(6.31f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.53f, 0.17f)
                lineToRelative(-2.03f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, 0.47f)
                lineToRelative(-0.06f, 2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.33f, 0.45f)
                lineToRelative(-2f, 0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.24f, 0.75f)
                lineToRelative(1.2f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.56f)
                lineToRelative(-1.2f, 1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, 0.75f)
                lineToRelative(2f, 0.72f)
                curveToRelative(0.19f, 0.06f, 0.32f, 0.25f, 0.33f, 0.45f)
                lineToRelative(0.06f, 2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, 0.46f)
                lineToRelative(2.03f, -0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, 0.18f)
                lineTo(7.6f, 15.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, 0f)
                lineTo(9.7f, 14.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.53f, -0.17f)
                lineToRelative(2.03f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.64f, -0.47f)
                lineToRelative(0.06f, -2.12f)
                curveToRelative(0.01f, -0.2f, 0.14f, -0.39f, 0.34f, -0.45f)
                lineToRelative(1.99f, -0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.24f, -0.75f)
                lineToRelative(-1.19f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.56f)
                lineToRelative(1.2f, -1.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.25f, -0.75f)
                lineToRelative(-2f, -0.72f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.33f, -0.45f)
                lineToRelative(-0.06f, -2.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.64f, -0.46f)
                lineToRelative(-2.03f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.53f, -0.18f)
                lineTo(8.4f, 0.2f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.02f to Color(0xFFFFC8D7), 0.81f to Color(0xFFFFFFFF), start = Offset(11.01f, 13.48f), end = Offset(3.67f, 8.72f), tileMode = TileMode.Clamp),
                fillAlpha = 0.95f,
            ) {
                moveTo(8.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.5f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(8.5f)
                horizontalLineTo(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(8.5f)
                verticalLineTo(5f)
                close()
            }
        }.build()
        return _AddStarburst16!!
    }

@Suppress("ObjectPropertyName")
private var _AddStarburst16: ImageVector? = null
