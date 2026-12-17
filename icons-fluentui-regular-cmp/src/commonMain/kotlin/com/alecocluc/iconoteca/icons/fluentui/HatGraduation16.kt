package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HatGraduation16: ImageVector
    get() {
        if (_HatGraduation16 != null) {
            return _HatGraduation16!!
        }
        _HatGraduation16 = ImageVector.Builder(
            name = "HatGraduation16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.37f, 2.45f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.74f, 0f)
                lineToRelative(-5.4f, 3.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.23f, 0.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.05f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(7.34f)
                lineToRelative(1f, 0.68f)
                verticalLineToRelative(3.68f)
                curveToRelative(0f, 0.12f, 0.04f, 0.23f, 0.12f, 0.32f)
                verticalLineToRelative(0.01f)
                lineToRelative(0.03f, 0.03f)
                arcToRelative(3.55f, 3.55f, 0f, false, false, 0.32f, 0.32f)
                arcTo(6.58f, 6.58f, 0f, false, false, 8f, 14.2f)
                arcToRelative(6.58f, 6.58f, 0f, false, false, 4.53f, -1.82f)
                arcToRelative(5.46f, 5.46f, 0f, false, false, 0.32f, -0.32f)
                lineToRelative(0.02f, -0.03f)
                horizontalLineToRelative(0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.12f, -0.33f)
                verticalLineTo(8.02f)
                lineToRelative(1.78f, -1.2f)
                curveToRelative(0.14f, -0.1f, 0.22f, -0.22f, 0.22f, -0.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.23f, -0.42f)
                lineToRelative(-5.4f, -3.53f)
                close()
                moveTo(12f, 8.7f)
                verticalLineToRelative(2.8f)
                arcToRelative(4.78f, 4.78f, 0f, false, true, -0.97f, 0.78f)
                curveToRelative(-0.72f, 0.46f, -1.75f, 0.92f, -3.03f, 0.92f)
                arcToRelative(5.58f, 5.58f, 0f, false, true, -4f, -1.7f)
                verticalLineTo(8.7f)
                lineToRelative(2.6f, 1.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.8f, 0f)
                lineTo(12f, 8.7f)
                close()
                moveToRelative(-8.5f, 3f)
                lineToRelative(-0.38f, 0.32f)
                lineToRelative(0.38f, -0.32f)
                close()
                moveToRelative(3.68f, -8.42f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.64f, 0f)
                lineTo(13.6f, 6.4f)
                lineTo(8.84f, 9.63f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.68f, 0f)
                lineTo(2.4f, 6.4f)
                lineToRelative(4.78f, -3.13f)
                close()
            }
        }.build()
        return _HatGraduation16!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation16: ImageVector? = null
