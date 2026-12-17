package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.ArrowClockwiseDashes16: ImageVector
    get() {
        if (_ArrowClockwiseDashes16 != null) {
            return _ArrowClockwiseDashes16!!
        }
        _ArrowClockwiseDashes16 = ImageVector.Builder(
            name = "ArrowClockwiseDashes16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 0.92f to Color(0xFF0067BF), start = Offset(3.69f, 2f), end = Offset(14f, 17.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.96f, 2.08f)
                arcToRelative(6.04f, 6.04f, 0f, false, false, -1.92f, 0f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, -0.54f, 0.66f)
                curveToRelative(0f, 0.5f, 0.5f, 0.85f, 0.98f, 0.79f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, 1.04f, 0f)
                curveToRelative(0.49f, 0.06f, 0.98f, -0.3f, 0.98f, -0.79f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, -0.54f, -0.66f)
                close()
                moveToRelative(-0.44f, 10.4f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, -1.04f, 0f)
                curveToRelative(-0.49f, -0.07f, -0.98f, 0.28f, -0.98f, 0.78f)
                curveToRelative(0f, 0.32f, 0.22f, 0.61f, 0.54f, 0.66f)
                arcToRelative(6.05f, 6.05f, 0f, false, false, 1.92f, 0f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, 0.54f, -0.66f)
                curveToRelative(0f, -0.5f, -0.5f, -0.85f, -0.98f, -0.79f)
                close()
                moveToRelative(1.98f, -0.3f)
                curveToRelative(0f, -0.27f, 0.14f, -0.53f, 0.35f, -0.7f)
                curveToRelative(0.23f, -0.19f, 0.44f, -0.4f, 0.63f, -0.63f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 0.7f, -0.35f)
                curveToRelative(0.6f, 0f, 0.98f, 0.62f, 0.62f, 1.1f)
                curveToRelative(-0.34f, 0.45f, -0.75f, 0.86f, -1.2f, 1.2f)
                curveToRelative(-0.48f, 0.36f, -1.1f, -0.02f, -1.1f, -0.62f)
                close()
                moveToRelative(0f, -8.36f)
                curveToRelative(0f, -0.6f, 0.62f, -0.98f, 1.1f, -0.62f)
                lineToRelative(0.4f, 0.33f)
                verticalLineToRelative(-0.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.6f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -0.5f, -0.48f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, -0.35f, -0.7f)
                close()
                moveToRelative(-7.3f, 0.59f)
                curveToRelative(-0.36f, 0.47f, 0.02f, 1.09f, 0.62f, 1.09f)
                curveToRelative(0.27f, 0f, 0.52f, -0.14f, 0.7f, -0.35f)
                curveToRelative(0.19f, -0.23f, 0.4f, -0.44f, 0.63f, -0.63f)
                arcToRelative(0.91f, 0.91f, 0f, false, false, 0.35f, -0.7f)
                curveToRelative(0f, -0.6f, -0.62f, -0.98f, -1.1f, -0.62f)
                curveToRelative(-0.45f, 0.34f, -0.86f, 0.75f, -1.2f, 1.2f)
                close()
                moveTo(2.08f, 7.04f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, 0.66f, -0.54f)
                curveToRelative(0.5f, 0f, 0.85f, 0.5f, 0.79f, 0.98f)
                arcToRelative(4.55f, 4.55f, 0f, false, false, 0f, 1.04f)
                curveToRelative(0.06f, 0.49f, -0.3f, 0.98f, -0.79f, 0.98f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, -0.66f, -0.54f)
                arcToRelative(6.04f, 6.04f, 0f, false, true, 0f, -1.92f)
                close()
                moveTo(3.2f, 11.6f)
                curveToRelative(-0.36f, -0.47f, 0.02f, -1.09f, 0.62f, -1.09f)
                curveToRelative(0.27f, 0f, 0.52f, 0.14f, 0.7f, 0.35f)
                curveToRelative(0.19f, 0.23f, 0.4f, 0.44f, 0.63f, 0.63f)
                curveToRelative(0.21f, 0.17f, 0.35f, 0.43f, 0.35f, 0.7f)
                curveToRelative(0f, 0.6f, -0.62f, 0.98f, -1.1f, 0.62f)
                arcToRelative(6.04f, 6.04f, 0f, false, true, -1.2f, -1.2f)
                close()
                moveToRelative(10.72f, -2.63f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, -0.66f, 0.54f)
                horizontalLineToRelative(-0.13f)
                curveToRelative(-0.43f, 0f, -0.74f, -0.43f, -0.68f, -0.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.49f, 0.21f)
                lineToRelative(-0.02f, 0.1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(7.97f, 0.57f), end = Offset(10.68f, 20.86f), tileMode = TileMode.Clamp),
            ) {
                moveTo(8.96f, 2.08f)
                arcToRelative(6.04f, 6.04f, 0f, false, false, -1.92f, 0f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, -0.54f, 0.66f)
                curveToRelative(0f, 0.5f, 0.5f, 0.85f, 0.98f, 0.79f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, 1.04f, 0f)
                curveToRelative(0.49f, 0.06f, 0.98f, -0.3f, 0.98f, -0.79f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, -0.54f, -0.66f)
                close()
                moveToRelative(-0.44f, 10.4f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, -1.04f, 0f)
                curveToRelative(-0.49f, -0.07f, -0.98f, 0.28f, -0.98f, 0.78f)
                curveToRelative(0f, 0.32f, 0.22f, 0.61f, 0.54f, 0.66f)
                arcToRelative(6.05f, 6.05f, 0f, false, false, 1.92f, 0f)
                arcToRelative(0.66f, 0.66f, 0f, false, false, 0.54f, -0.66f)
                curveToRelative(0f, -0.5f, -0.5f, -0.85f, -0.98f, -0.79f)
                close()
                moveToRelative(1.98f, -0.3f)
                curveToRelative(0f, -0.27f, 0.14f, -0.53f, 0.35f, -0.7f)
                curveToRelative(0.23f, -0.19f, 0.44f, -0.4f, 0.63f, -0.63f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, 0.7f, -0.35f)
                curveToRelative(0.6f, 0f, 0.98f, 0.62f, 0.62f, 1.1f)
                curveToRelative(-0.34f, 0.45f, -0.75f, 0.86f, -1.2f, 1.2f)
                curveToRelative(-0.48f, 0.36f, -1.1f, -0.02f, -1.1f, -0.62f)
                close()
                moveToRelative(0f, -8.36f)
                curveToRelative(0f, -0.6f, 0.62f, -0.98f, 1.1f, -0.62f)
                lineToRelative(0.4f, 0.33f)
                verticalLineToRelative(-0.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.6f)
                arcToRelative(4.54f, 4.54f, 0f, false, false, -0.5f, -0.48f)
                arcToRelative(0.91f, 0.91f, 0f, false, true, -0.35f, -0.7f)
                close()
                moveToRelative(-7.3f, 0.59f)
                curveToRelative(-0.36f, 0.47f, 0.02f, 1.09f, 0.62f, 1.09f)
                curveToRelative(0.27f, 0f, 0.52f, -0.14f, 0.7f, -0.35f)
                curveToRelative(0.19f, -0.23f, 0.4f, -0.44f, 0.63f, -0.63f)
                arcToRelative(0.91f, 0.91f, 0f, false, false, 0.35f, -0.7f)
                curveToRelative(0f, -0.6f, -0.62f, -0.98f, -1.1f, -0.62f)
                curveToRelative(-0.45f, 0.34f, -0.86f, 0.75f, -1.2f, 1.2f)
                close()
                moveTo(2.08f, 7.04f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, 0.66f, -0.54f)
                curveToRelative(0.5f, 0f, 0.85f, 0.5f, 0.79f, 0.98f)
                arcToRelative(4.55f, 4.55f, 0f, false, false, 0f, 1.04f)
                curveToRelative(0.06f, 0.49f, -0.3f, 0.98f, -0.79f, 0.98f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, -0.66f, -0.54f)
                arcToRelative(6.04f, 6.04f, 0f, false, true, 0f, -1.92f)
                close()
                moveTo(3.2f, 11.6f)
                curveToRelative(-0.36f, -0.47f, 0.02f, -1.09f, 0.62f, -1.09f)
                curveToRelative(0.27f, 0f, 0.52f, 0.14f, 0.7f, 0.35f)
                curveToRelative(0.19f, 0.23f, 0.4f, 0.44f, 0.63f, 0.63f)
                curveToRelative(0.21f, 0.17f, 0.35f, 0.43f, 0.35f, 0.7f)
                curveToRelative(0f, 0.6f, -0.62f, 0.98f, -1.1f, 0.62f)
                arcToRelative(6.04f, 6.04f, 0f, false, true, -1.2f, -1.2f)
                close()
                moveToRelative(10.72f, -2.63f)
                arcToRelative(0.66f, 0.66f, 0f, false, true, -0.66f, 0.54f)
                horizontalLineToRelative(-0.13f)
                curveToRelative(-0.43f, 0f, -0.74f, -0.43f, -0.68f, -0.86f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.49f, 0.21f)
                lineToRelative(-0.02f, 0.1f)
                close()
            }
        }.build()
        return _ArrowClockwiseDashes16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowClockwiseDashes16: ImageVector? = null
