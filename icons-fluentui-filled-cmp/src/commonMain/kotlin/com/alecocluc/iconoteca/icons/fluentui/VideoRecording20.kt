package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoRecording20: ImageVector
    get() {
        if (_VideoRecording20 != null) {
            return _VideoRecording20!!
        }
        _VideoRecording20 = ImageVector.Builder(
            name = "VideoRecording20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 13f, 6.5f)
                verticalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, 2.45f)
                verticalLineTo(12.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7.5f, 9f)
                horizontalLineToRelative(-4f)
                curveToRelative(-0.54f, 0f, -1.05f, 0.12f, -1.5f, 0.34f)
                verticalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 4f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(3.5f, 8.08f)
                verticalLineTo(7.93f)
                lineToRelative(2.77f, -2.31f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.23f, 0.57f)
                verticalLineToRelative(7.67f)
                curveToRelative(0f, 0.64f, -0.75f, 0.99f, -1.24f, 0.57f)
                lineTo(14f, 12.08f)
                close()
                moveTo(1f, 12.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 10f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 19f)
                horizontalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 16.5f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(4.02f, 0.03f)
                arcToRelative(0.45f, 0.45f, 0f, false, false, -0.45f, -0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.14f, 0.36f)
                verticalLineToRelative(3.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.14f, 0.35f)
                arcToRelative(0.45f, 0.45f, 0f, false, false, 0.48f, 0.13f)
                arcToRelative(0.52f, 0.52f, 0f, false, false, 0.13f, -0.06f)
                lineToRelative(2.3f, -1.57f)
                curveToRelative(0.06f, -0.04f, 0.12f, -0.1f, 0.16f, -0.18f)
                arcToRelative(0.54f, 0.54f, 0f, false, false, 0f, -0.49f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.17f, -0.18f)
                lineToRelative(-2.3f, -1.5f)
                close()
            }
        }.build()
        return _VideoRecording20!!
    }

@Suppress("ObjectPropertyName")
private var _VideoRecording20: ImageVector? = null
