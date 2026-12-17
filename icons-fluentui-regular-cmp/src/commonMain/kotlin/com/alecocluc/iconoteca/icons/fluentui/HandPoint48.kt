package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HandPoint48: ImageVector
    get() {
        if (_HandPoint48 != null) {
            return _HandPoint48!!
        }
        _HandPoint48 = ImageVector.Builder(
            name = "HandPoint48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 20.5f, 9f)
                verticalLineToRelative(14.75f)
                arcToRelative(1.24f, 1.24f, 0f, false, true, -1.75f, 1.14f)
                lineToRelative(-3.72f, -1.66f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, -8.36f, 2.2f)
                curveToRelative(11.3f, 5.02f, 15.59f, 9.8f, 17.48f, 13.85f)
                curveToRelative(0.71f, 1.52f, 2.11f, 2.4f, 3.46f, 2.19f)
                lineToRelative(7.07f, -1.1f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.25f, -2.05f)
                lineToRelative(2.37f, -9.55f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, -5.49f, -8.3f)
                lineToRelative(-7.25f, -1.15f)
                curveToRelative(-0.6f, -0.1f, -1.06f, -0.62f, -1.06f, -1.24f)
                verticalLineTo(9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 23f, 6.5f)
                close()
                moveTo(18f, 9f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                verticalLineToRelative(8.01f)
                lineToRelative(6.2f, 1f)
                arcToRelative(9.25f, 9.25f, 0f, false, true, 7.52f, 11.36f)
                lineToRelative(-2.37f, 9.55f)
                arcToRelative(5.25f, 5.25f, 0f, false, true, -4.3f, 3.92f)
                lineTo(28f, 43.94f)
                curveToRelative(-2.74f, 0.42f, -5.06f, -1.38f, -6.1f, -3.6f)
                curveTo(20.32f, 37f, 16.57f, 32.5f, 5.3f, 27.55f)
                arcToRelative(2.17f, 2.17f, 0f, false, true, -0.95f, -3.16f)
                arcToRelative(9.4f, 9.4f, 0f, false, true, 11.7f, -3.44f)
                lineToRelative(1.95f, 0.87f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _HandPoint48!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint48: ImageVector? = null
