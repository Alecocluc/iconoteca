package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HandLeftChat16: ImageVector
    get() {
        if (_HandLeftChat16 != null) {
            return _HandLeftChat16!!
        }
        _HandLeftChat16 = ImageVector.Builder(
            name = "HandLeftChat16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(6.5f)
                curveToRelative(0f, 0.23f, 0.15f, 0.42f, 0.36f, 0.48f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.87f, 6.8f)
                lineToRelative(-0.35f, 1.15f)
                curveToRelative(-0.7f, -0.17f, -1.3f, -0.64f, -1.66f, -1.27f)
                arcToRelative(35.67f, 35.67f, 0f, false, false, -3.34f, -4.82f)
                lineToRelative(-0.02f, -0.01f)
                verticalLineToRelative(-0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.03f, -0.67f)
                curveToRelative(0.35f, -0.35f, 0.76f, -0.5f, 1.18f, -0.49f)
                curveToRelative(0.4f, 0.01f, 0.78f, 0.16f, 1.1f, 0.34f)
                curveToRelative(0.2f, 0.11f, 0.4f, 0.24f, 0.57f, 0.38f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(1.75f)
                close()
                moveToRelative(4f, 4.34f)
                curveToRelative(-0.53f, 0.1f, -1.04f, 0.27f, -1.51f, 0.52f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 6.5f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3.34f)
                close()
                moveToRelative(2.5f, 0.12f)
                arcTo(5.5f, 5.5f, 0f, false, false, 11.5f, 6f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(6.2f)
                close()
                moveToRelative(3f, 5.29f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.68f, 3.94f)
                lineToRelative(-1.8f, 0.54f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.5f, -0.5f)
                lineToRelative(0.54f, -1.8f)
                arcTo(4.5f, 4.5f, 0f, true, true, 16f, 11.5f)
                close()
                moveTo(9.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(9f, 12.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _HandLeftChat16!!
    }

@Suppress("ObjectPropertyName")
private var _HandLeftChat16: ImageVector? = null
