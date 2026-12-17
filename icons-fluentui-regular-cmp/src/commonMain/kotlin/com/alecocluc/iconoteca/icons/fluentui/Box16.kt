package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Box16: ImageVector
    get() {
        if (_Box16 != null) {
            return _Box16!!
        }
        _Box16 = ImageVector.Builder(
            name = "Box16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.92f, 1.38f)
                arcToRelative(3f, 3f, 0f, false, true, 2.16f, 0f)
                lineToRelative(4.96f, 1.9f)
                curveToRelative(0.58f, 0.23f, 0.96f, 0.79f, 0.96f, 1.4f)
                verticalLineToRelative(6.63f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.96f, 1.4f)
                lineToRelative(-4.96f, 1.91f)
                arcToRelative(3f, 3f, 0f, false, true, -2.16f, 0f)
                lineToRelative(-4.96f, -1.9f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.96f, -1.4f)
                verticalLineTo(4.68f)
                curveToRelative(0f, -0.62f, 0.38f, -1.18f, 0.96f, -1.4f)
                lineToRelative(4.96f, -1.91f)
                close()
                moveToRelative(1.8f, 0.93f)
                arcToRelative(2f, 2f, 0f, false, false, -1.44f, 0f)
                lineToRelative(-1.38f, 0.53f)
                lineToRelative(5.59f, 2.12f)
                lineToRelative(1.95f, -0.83f)
                lineTo(8.72f, 2.3f)
                close()
                moveTo(14f, 4.97f)
                lineTo(8.5f, 7.33f)
                verticalLineToRelative(6.43f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, -0.07f)
                lineToRelative(4.96f, -1.91f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.32f, -0.47f)
                verticalLineTo(4.97f)
                close()
                moveToRelative(-6.5f, 8.79f)
                verticalLineTo(7.33f)
                lineTo(2f, 4.97f)
                verticalLineToRelative(6.34f)
                curveToRelative(0f, 0.2f, 0.13f, 0.4f, 0.32f, 0.47f)
                lineToRelative(4.96f, 1.9f)
                arcToRelative(2f, 2f, 0f, false, false, 0.22f, 0.08f)
                close()
                moveTo(2.56f, 4.13f)
                lineTo(8f, 6.46f)
                lineToRelative(2.16f, -0.93f)
                lineTo(4.5f, 3.38f)
                lineToRelative(-1.94f, 0.75f)
                close()
            }
        }.build()
        return _Box16!!
    }

@Suppress("ObjectPropertyName")
private var _Box16: ImageVector? = null
