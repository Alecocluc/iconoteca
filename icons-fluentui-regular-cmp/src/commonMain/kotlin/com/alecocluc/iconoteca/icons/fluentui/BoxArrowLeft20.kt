package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoxArrowLeft20: ImageVector
    get() {
        if (_BoxArrowLeft20 != null) {
            return _BoxArrowLeft20!!
        }
        _BoxArrowLeft20 = ImageVector.Builder(
            name = "BoxArrowLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.3f, 2.48f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.6f, 0f)
                lineToRelative(-5.76f, 2.3f)
                arcTo(1.5f, 1.5f, 0f, false, false, 2f, 6.18f)
                verticalLineToRelative(7.64f)
                curveToRelative(0f, 0.62f, 0.37f, 1.17f, 0.94f, 1.4f)
                lineToRelative(5.76f, 2.3f)
                curveToRelative(0.44f, 0.17f, 0.9f, 0.26f, 1.38f, 0.25f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.62f, -1.06f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -0.39f, -0.12f)
                lineToRelative(-5.76f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.31f, -0.47f)
                verticalLineTo(6.24f)
                lineToRelative(6.5f, 2.6f)
                verticalLineToRelative(3.36f)
                curveToRelative(0.25f, -0.54f, 0.6f, -1.04f, 1f, -1.48f)
                verticalLineTo(8.84f)
                lineToRelative(6.5f, -2.6f)
                verticalLineTo(9.6f)
                curveToRelative(0.36f, 0.18f, 0.7f, 0.4f, 1f, 0.66f)
                verticalLineTo(6.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.94f, -1.4f)
                lineToRelative(-5.76f, -2.3f)
                close()
                moveToRelative(-2.23f, 0.93f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.86f, 0f)
                lineToRelative(5.22f, 2.09f)
                lineToRelative(-2.27f, 0.91f)
                lineToRelative(-6.16f, -2.46f)
                lineToRelative(1.35f, -0.54f)
                close()
                moveToRelative(-2.7f, 1.08f)
                lineToRelative(6.16f, 2.46f)
                lineTo(10f, 7.96f)
                lineTo(3.85f, 5.5f)
                lineToRelative(2.53f, -1.01f)
                close()
                moveToRelative(12.63f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 9f, 0f)
                close()
                moveToRelative(-6.86f, -0.34f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.71f, 0.7f)
                lineTo(13.71f, 14f)
                horizontalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.14f, -0.35f)
                close()
            }
        }.build()
        return _BoxArrowLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _BoxArrowLeft20: ImageVector? = null
