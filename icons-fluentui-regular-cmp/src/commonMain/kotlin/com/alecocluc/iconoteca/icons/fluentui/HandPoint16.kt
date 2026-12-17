package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HandPoint16: ImageVector
    get() {
        if (_HandPoint16 != null) {
            return _HandPoint16!!
        }
        _HandPoint16 = ImageVector.Builder(
            name = "HandPoint16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(4.97f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.46f)
                lineToRelative(-1.34f, -0.59f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.89f, 0.63f)
                curveToRelative(1.96f, 0.86f, 3.23f, 1.62f, 4.1f, 2.36f)
                curveToRelative(0.9f, 0.76f, 1.34f, 1.5f, 1.7f, 2.26f)
                curveToRelative(0.28f, 0.62f, 0.9f, 0.98f, 1.55f, 0.9f)
                lineToRelative(2.07f, -0.29f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.25f, -1.12f)
                lineToRelative(0.69f, -2.73f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.05f, -3.08f)
                lineToRelative(-1.96f, -0.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.42f, -0.5f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                close()
                moveTo(6f, 3f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                verticalLineToRelative(2.55f)
                lineToRelative(1.54f, 0.23f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 2.86f, 4.3f)
                lineToRelative(-0.69f, 2.74f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.09f, 1.88f)
                lineToRelative(-2.07f, 0.27f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.6f, -1.47f)
                arcToRelative(5.14f, 5.14f, 0f, false, false, -1.44f, -1.91f)
                arcToRelative(16.2f, 16.2f, 0f, false, false, -3.98f, -2.27f)
                arcToRelative(0.88f, 0.88f, 0f, false, true, -0.34f, -1.35f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.18f, -1.04f)
                lineTo(6f, 7.2f)
                verticalLineTo(3f)
                close()
            }
        }.build()
        return _HandPoint16!!
    }

@Suppress("ObjectPropertyName")
private var _HandPoint16: ImageVector? = null
