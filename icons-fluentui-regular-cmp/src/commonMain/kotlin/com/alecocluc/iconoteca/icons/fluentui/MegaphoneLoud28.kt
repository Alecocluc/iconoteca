package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MegaphoneLoud28: ImageVector
    get() {
        if (_MegaphoneLoud28 != null) {
            return _MegaphoneLoud28!!
        }
        _MegaphoneLoud28 = ImageVector.Builder(
            name = "MegaphoneLoud28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.53f, 4.47f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.44f, 0.38f)
                lineToRelative(0.65f, -2.41f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.45f, -0.39f)
                lineToRelative(-0.64f, 2.42f)
                close()
                moveToRelative(7.25f, -1.25f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(10.18f, 23.7f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 8.47f, -4.23f)
                lineToRelative(3.83f, -1.91f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 0.71f, -4.4f)
                lineTo(14.85f, 4.8f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -4.4f, 0.71f)
                lineTo(3.29f, 19.83f)
                arcTo(2.75f, 2.75f, 0f, false, false, 3.81f, 23f)
                lineTo(5f, 24.2f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 3.17f, 0.5f)
                lineToRelative(2.01f, -1f)
                close()
                moveToRelative(1.35f, -0.67f)
                lineToRelative(5.78f, -2.89f)
                arcToRelative(3.24f, 3.24f, 0f, false, true, -3.06f, 4.36f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -2.72f, -1.47f)
                close()
                moveToRelative(0.26f, -16.84f)
                curveToRelative(0.38f, -0.76f, 1.4f, -0.93f, 2f, -0.32f)
                lineToRelative(8.34f, 8.34f)
                curveToRelative(0.6f, 0.6f, 0.44f, 1.62f, -0.32f, 2f)
                lineTo(7.5f, 23.37f)
                curveToRelative(-0.48f, 0.24f, -1.06f, 0.14f, -1.44f, -0.24f)
                lineToRelative(-1.2f, -1.19f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.23f, -1.44f)
                lineTo(11.8f, 6.2f)
                close()
                moveTo(22.5f, 9.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _MegaphoneLoud28!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud28: ImageVector? = null
