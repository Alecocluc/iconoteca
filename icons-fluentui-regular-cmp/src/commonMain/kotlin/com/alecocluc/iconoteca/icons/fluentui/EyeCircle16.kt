package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeCircle16: ImageVector
    get() {
        if (_EyeCircle16 != null) {
            return _EyeCircle16!!
        }
        _EyeCircle16 = ImageVector.Builder(
            name = "EyeCircle16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(0f, 2.5f)
                curveToRelative(1.43f, 0f, 2.55f, 0.71f, 3.3f, 1.46f)
                arcToRelative(5.69f, 5.69f, 0f, false, true, 1.1f, 1.58f)
                curveToRelative(0.05f, 0.13f, 0.1f, 0.3f, 0.1f, 0.46f)
                curveToRelative(0f, 0.16f, -0.05f, 0.33f, -0.1f, 0.46f)
                arcToRelative(5.68f, 5.68f, 0f, false, true, -1.1f, 1.58f)
                arcTo(4.67f, 4.67f, 0f, false, true, 8f, 11.5f)
                arcToRelative(4.67f, 4.67f, 0f, false, true, -3.3f, -1.46f)
                arcToRelative(5.68f, 5.68f, 0f, false, true, -1.1f, -1.58f)
                arcTo(1.3f, 1.3f, 0f, false, true, 3.5f, 8f)
                curveToRelative(0f, -0.16f, 0.05f, -0.33f, 0.1f, -0.46f)
                arcToRelative(5.69f, 5.69f, 0f, false, true, 1.1f, -1.58f)
                arcTo(4.67f, 4.67f, 0f, false, true, 8f, 4.5f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(-1.07f, 0f, -1.95f, 0.54f, -2.58f, 1.17f)
                arcToRelative(4.69f, 4.69f, 0f, false, false, -0.89f, 1.24f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, -0.03f, 0.09f)
                lineToRelative(0.03f, 0.09f)
                lineToRelative(0.17f, 0.34f)
                curveToRelative(0.16f, 0.27f, 0.4f, 0.6f, 0.72f, 0.9f)
                arcTo(3.68f, 3.68f, 0f, false, false, 8f, 10.5f)
                curveToRelative(1.07f, 0f, 1.95f, -0.54f, 2.58f, -1.17f)
                arcToRelative(4.69f, 4.69f, 0f, false, false, 0.89f, -1.24f)
                lineTo(11.5f, 8f)
                lineToRelative(-0.03f, -0.09f)
                lineToRelative(-0.17f, -0.34f)
                curveToRelative(-0.16f, -0.27f, -0.4f, -0.6f, -0.72f, -0.9f)
                arcTo(3.68f, 3.68f, 0f, false, false, 8f, 5.5f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _EyeCircle16!!
    }

@Suppress("ObjectPropertyName")
private var _EyeCircle16: ImageVector? = null
