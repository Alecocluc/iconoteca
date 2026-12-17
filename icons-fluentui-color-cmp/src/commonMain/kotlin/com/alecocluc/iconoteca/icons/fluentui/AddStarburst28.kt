package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.AddStarburst28: ImageVector
    get() {
        if (_AddStarburst28 != null) {
            return _AddStarburst28!!
        }
        _AddStarburst28 = ImageVector.Builder(
            name = "AddStarburst28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = Brush.radialGradient(0f to Color(0xFFFFC470), 0.25f to Color(0xFFFF835C), 0.55f to Color(0xFFF24A9D), 0.81f to Color(0xFFB339F0), center = Offset(30.82f, 30.8f), radius = 57.4844f, tileMode = TileMode.Clamp),
            ) {
                moveTo(14.78f, 1.38f)
                arcToRelative(1f, 1f, 0f, false, false, -1.57f, 0f)
                lineToRelative(-1.82f, 2.33f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.29f, 0.08f)
                lineTo(8.37f, 2.68f)
                arcTo(1f, 1f, 0f, false, false, 7f, 3.47f)
                lineToRelative(-0.4f, 2.92f)
                curveToRelative(-0.02f, 0.11f, -0.1f, 0.2f, -0.21f, 0.21f)
                lineTo(3.46f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -0.79f, 1.38f)
                lineToRelative(1.11f, 2.73f)
                curveToRelative(0.05f, 0.1f, 0.02f, 0.22f, -0.07f, 0.29f)
                lineToRelative(-2.33f, 1.81f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.58f)
                lineTo(3.7f, 16.6f)
                curveToRelative(0.09f, 0.07f, 0.12f, 0.19f, 0.07f, 0.3f)
                lineToRelative(-1.1f, 2.73f)
                arcToRelative(1f, 1f, 0f, false, false, 0.78f, 1.36f)
                lineToRelative(2.93f, 0.4f)
                curveToRelative(0.1f, 0.02f, 0.2f, 0.1f, 0.2f, 0.22f)
                lineTo(7f, 24.53f)
                arcToRelative(1f, 1f, 0f, false, false, 1.37f, 0.8f)
                lineToRelative(2.73f, -1.12f)
                curveToRelative(0.1f, -0.04f, 0.23f, -0.01f, 0.3f, 0.08f)
                lineToRelative(1.8f, 2.33f)
                arcToRelative(1f, 1f, 0f, false, false, 1.58f, 0f)
                lineToRelative(1.81f, -2.33f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.3f, -0.08f)
                lineToRelative(2.73f, 1.11f)
                arcToRelative(1f, 1f, 0f, false, false, 1.37f, -0.79f)
                lineToRelative(0.4f, -2.92f)
                curveToRelative(0.02f, -0.11f, 0.1f, -0.2f, 0.21f, -0.21f)
                lineToRelative(2.93f, -0.4f)
                arcToRelative(1f, 1f, 0f, false, false, 0.79f, -1.37f)
                lineToRelative(-1.12f, -2.74f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.08f, -0.29f)
                lineToRelative(2.33f, -1.81f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.58f)
                lineToRelative(-2.33f, -1.81f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.08f, -0.3f)
                lineToRelative(1.12f, -2.72f)
                arcToRelative(1f, 1f, 0f, false, false, -0.8f, -1.37f)
                lineToRelative(-2.92f, -0.4f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.2f, -0.22f)
                lineToRelative(-0.41f, -2.92f)
                arcToRelative(1f, 1f, 0f, false, false, -1.37f, -0.79f)
                lineToRelative(-2.73f, 1.11f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.3f, -0.08f)
                lineToRelative(-1.8f, -2.33f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.02f to Color(0xFFFFC8D7), 0.81f to Color(0xFFFFFFFF), start = Offset(19.17f, 23.39f), end = Offset(6.58f, 15.23f), tileMode = TileMode.Clamp),
                fillAlpha = 0.95f,
            ) {
                moveTo(14f, 8f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-4.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(4.5f)
                verticalLineToRelative(-4.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _AddStarburst28!!
    }

@Suppress("ObjectPropertyName")
private var _AddStarburst28: ImageVector? = null
