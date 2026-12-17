package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Run16: ImageVector
    get() {
        if (_Run16 != null) {
            return _Run16!!
        }
        _Run16 = ImageVector.Builder(
            name = "Run16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1.42f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, -0.59f, -0.41f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.41f, 0.5f)
                curveToRelative(-1.21f, 0.3f, -1.98f, 0.9f, -2.44f, 1.63f)
                arcTo(4.22f, 4.22f, 0f, false, false, 2f, 5.37f)
                verticalLineToRelative(0.32f)
                lineToRelative(-0.72f, 0.99f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.37f, 2.11f)
                lineToRelative(5.93f, 4.07f)
                arcTo(6.5f, 6.5f, 0f, false, false, 11.26f, 14f)
                horizontalLineToRelative(1.5f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, 2.21f, -2.58f)
                curveToRelative(-0.17f, -1.09f, -1.12f, -1.84f, -1.99f, -2.22f)
                curveToRelative(-0.32f, -0.15f, -0.6f, -0.34f, -0.77f, -0.6f)
                lineToRelative(-2.1f, -3.61f)
                curveToRelative(0.26f, -0.06f, 0.43f, -0.3f, 0.38f, -0.57f)
                arcToRelative(0.51f, 0.51f, 0f, false, false, -0.58f, -0.41f)
                curveToRelative(-1.87f, 0.3f, -3.6f, -0.9f, -3.91f, -2.59f)
                close()
                moveTo(3.4f, 3.67f)
                curveToRelative(0.18f, -0.29f, 0.44f, -0.57f, 0.82f, -0.8f)
                lineTo(5.4f, 4.9f)
                curveToRelative(0.22f, 0.38f, 0.06f, 0.87f, -0.34f, 1.06f)
                lineToRelative(-1.34f, 0.61f)
                lineToRelative(-0.72f, -0.5f)
                verticalLineToRelative(-0.7f)
                curveToRelative(0f, -0.57f, 0.1f, -1.18f, 0.41f, -1.7f)
                close()
                moveTo(7.3f, 9.04f)
                lineTo(4.9f, 7.39f)
                lineToRelative(2.46f, -1.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 0.29f)
                lineToRelative(0.54f, 0.93f)
                curveToRelative(0.22f, 0.37f, 0.08f, 0.84f, -0.3f, 1.04f)
                lineToRelative(-1.3f, 0.69f)
                close()
                moveTo(2.38f, 6.87f)
                lineToRelative(6.3f, 4.34f)
                curveToRelative(0.76f, 0.51f, 1.65f, 0.79f, 2.56f, 0.79f)
                horizontalLineToRelative(2.74f)
                curveToRelative(-0.11f, 0.57f, -0.62f, 1f, -1.22f, 1f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -3.11f, -0.96f)
                lineTo(2.22f, 7.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.13f, -0.7f)
                lineToRelative(0.3f, -0.4f)
                close()
            }
        }.build()
        return _Run16!!
    }

@Suppress("ObjectPropertyName")
private var _Run16: ImageVector? = null
