package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Guitar16: ImageVector
    get() {
        if (_Guitar16 != null) {
            return _Guitar16!!
        }
        _Guitar16 = ImageVector.Builder(
            name = "Guitar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.78f, 9.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                close()
                moveToRelative(2.7f, -1.81f)
                lineToRelative(3.03f, -3.03f)
                curveToRelative(0.39f, -0.39f, 0.39f, -1f, 0f, -1.39f)
                lineToRelative(-0.56f, -0.56f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, -1.39f, 0f)
                lineTo(8.53f, 5.52f)
                arcToRelative(1.67f, 1.67f, 0f, false, false, -2.4f, 0.67f)
                lineToRelative(-0.24f, 0.48f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, -0.32f, 0.16f)
                horizontalLineToRelative(-0.04f)
                arcTo(2.82f, 2.82f, 0f, false, false, 2.72f, 7.9f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 0.33f, 4.7f)
                lineToRelative(0.35f, 0.35f)
                arcToRelative(3.6f, 3.6f, 0f, false, false, 4.7f, 0.33f)
                arcToRelative(2.82f, 2.82f, 0f, false, false, 1.08f, -2.8f)
                lineToRelative(-0.01f, -0.05f)
                arcToRelative(0.3f, 0.3f, 0f, false, true, 0.16f, -0.32f)
                lineToRelative(0.48f, -0.25f)
                curveToRelative(0.91f, -0.45f, 1.19f, -1.58f, 0.67f, -2.39f)
                close()
                moveToRelative(0.4f, -2.88f)
                lineToRelative(0.53f, 0.53f)
                lineTo(9.45f, 7.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(0.1f, 0.1f)
                curveToRelative(0.32f, 0.32f, 0.23f, 0.87f, -0.18f, 1.08f)
                lineToRelative(-0.5f, 0.24f)
                curveToRelative(-0.51f, 0.26f, -0.8f, 0.84f, -0.68f, 1.41f)
                verticalLineToRelative(0.05f)
                curveToRelative(0.14f, 0.68f, -0.13f, 1.4f, -0.69f, 1.81f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, -3.39f, -0.24f)
                lineToRelative(-0.35f, -0.35f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, -0.24f, -3.4f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, 1.81f, -0.69f)
                lineToRelative(0.05f, 0.01f)
                arcToRelative(1.3f, 1.3f, 0f, false, false, 1.4f, -0.69f)
                lineToRelative(0.25f, -0.49f)
                curveToRelative(0.2f, -0.4f, 0.76f, -0.5f, 1.08f, -0.17f)
                lineToRelative(0.1f, 0.1f)
                curveToRelative(0.19f, 0.19f, 0.5f, 0.19f, 0.7f, 0f)
                lineToRelative(1.97f, -1.97f)
                close()
                moveToRelative(0.7f, -0.71f)
                lineToRelative(0.67f, -0.67f)
                lineToRelative(0.54f, 0.53f)
                lineToRelative(-0.67f, 0.68f)
                lineToRelative(-0.54f, -0.54f)
                close()
            }
        }.build()
        return _Guitar16!!
    }

@Suppress("ObjectPropertyName")
private var _Guitar16: ImageVector? = null
