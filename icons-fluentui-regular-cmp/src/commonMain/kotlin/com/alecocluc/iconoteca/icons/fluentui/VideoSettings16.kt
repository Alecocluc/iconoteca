package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoSettings16: ImageVector
    get() {
        if (_VideoSettings16 != null) {
            return _VideoSettings16!!
        }
        _VideoSettings16 = ImageVector.Builder(
            name = "VideoSettings16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 1f, 4.5f)
                verticalLineToRelative(2.76f)
                curveToRelative(0.3f, -0.26f, 0.64f, -0.48f, 1f, -0.66f)
                verticalLineTo(4.5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.24f, -0.06f, 0.47f, -0.16f, 0.68f)
                curveToRelative(0.1f, 0.42f, 0.16f, 0.86f, 0.16f, 1.32f)
                curveToRelative(0.6f, -0.46f, 1f, -1.18f, 1f, -2f)
                verticalLineToRelative(-0.13f)
                lineToRelative(2.04f, 1.4f)
                curveToRelative(0.82f, 0.58f, 1.96f, -0.01f, 1.96f, -1.02f)
                verticalLineToRelative(-5.5f)
                curveToRelative(0f, -1f, -1.14f, -1.6f, -1.96f, -1.03f)
                lineTo(11f, 4.62f)
                verticalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 2f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(11f, 5.84f)
                lineToRelative(2.6f, -1.8f)
                curveToRelative(0.17f, -0.1f, 0.4f, 0.01f, 0.4f, 0.21f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(11f, 8.16f)
                verticalLineToRelative(-2.3f)
                close()
                moveToRelative(-8.93f, 2.6f)
                arcToRelative(2f, 2f, 0f, false, true, -1.43f, 2.48f)
                lineToRelative(-0.47f, 0.12f)
                arcToRelative(4.71f, 4.71f, 0f, false, false, 0.01f, 1.01f)
                lineToRelative(0.35f, 0.09f)
                arcTo(2f, 2f, 0f, false, true, 2f, 14.66f)
                lineToRelative(-0.13f, 0.42f)
                curveToRelative(0.26f, 0.2f, 0.54f, 0.38f, 0.84f, 0.52f)
                lineToRelative(0.32f, -0.35f)
                arcToRelative(2f, 2f, 0f, false, true, 2.91f, 0f)
                lineToRelative(0.34f, 0.36f)
                curveToRelative(0.3f, -0.13f, 0.57f, -0.3f, 0.82f, -0.5f)
                lineToRelative(-0.15f, -0.55f)
                arcToRelative(2f, 2f, 0f, false, true, 1.43f, -2.48f)
                lineToRelative(0.46f, -0.12f)
                arcToRelative(4.7f, 4.7f, 0f, false, false, -0.01f, -1.01f)
                lineToRelative(-0.35f, -0.09f)
                arcTo(2f, 2f, 0f, false, true, 7f, 8.34f)
                lineToRelative(0.13f, -0.42f)
                curveToRelative(-0.26f, -0.2f, -0.54f, -0.38f, -0.84f, -0.52f)
                lineToRelative(-0.32f, 0.35f)
                arcToRelative(2f, 2f, 0f, false, true, -2.91f, 0f)
                lineToRelative(-0.34f, -0.36f)
                curveToRelative(-0.3f, 0.13f, -0.57f, 0.3f, -0.82f, 0.5f)
                lineToRelative(0.16f, 0.55f)
                close()
                moveTo(4.5f, 12.5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
            }
        }.build()
        return _VideoSettings16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoSettings16: ImageVector? = null
