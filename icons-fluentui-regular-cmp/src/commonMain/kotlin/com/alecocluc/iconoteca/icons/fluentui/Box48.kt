package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Box48: ImageVector
    get() {
        if (_Box48 != null) {
            return _Box48!!
        }
        _Box48 = ImageVector.Builder(
            name = "Box48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.32f, 4.83f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -4.64f, 0f)
                lineToRelative(-15f, 6f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 14.78f)
                verticalLineToRelative(18.44f)
                curveToRelative(0f, 1.74f, 1.06f, 3.3f, 2.67f, 3.94f)
                lineToRelative(15f, 6f)
                curveToRelative(1.5f, 0.6f, 3.16f, 0.6f, 4.65f, 0f)
                lineToRelative(15f, -6f)
                arcTo(4.25f, 4.25f, 0f, false, false, 44f, 33.22f)
                verticalLineTo(14.78f)
                curveToRelative(0f, -1.74f, -1.06f, -3.3f, -2.67f, -3.95f)
                lineToRelative(-15f, -6f)
                close()
                moveToRelative(-3.71f, 2.32f)
                curveToRelative(0.9f, -0.35f, 1.89f, -0.35f, 2.78f, 0f)
                lineToRelative(14f, 5.6f)
                lineToRelative(-6.02f, 2.4f)
                lineTo(18f, 9f)
                lineToRelative(4.62f, -1.85f)
                close()
                moveToRelative(-7.98f, 3.2f)
                lineTo(30f, 16.5f)
                lineTo(24f, 18.9f)
                lineTo(8.62f, 12.75f)
                lineToRelative(6f, -2.4f)
                close()
                moveTo(6.5f, 14.6f)
                lineToRelative(16.24f, 6.5f)
                verticalLineToRelative(19.8f)
                lineToRelative(-0.14f, -0.05f)
                lineToRelative(-15.01f, -6f)
                curveToRelative(-0.66f, -0.27f, -1.1f, -0.92f, -1.1f, -1.63f)
                verticalLineTo(14.6f)
                close()
                moveToRelative(18.74f, 26.3f)
                verticalLineTo(21.1f)
                lineToRelative(16.24f, -6.5f)
                lineToRelative(0.01f, 0.18f)
                verticalLineToRelative(18.44f)
                curveToRelative(0f, 0.71f, -0.44f, 1.36f, -1.1f, 1.62f)
                lineToRelative(-15f, 6f)
                lineToRelative(-0.15f, 0.06f)
                close()
            }
        }.build()
        return _Box48!!
    }

@Suppress("ObjectPropertyName")
private var _Box48: ImageVector? = null
