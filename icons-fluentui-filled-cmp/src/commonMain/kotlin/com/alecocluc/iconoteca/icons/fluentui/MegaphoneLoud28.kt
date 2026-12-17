package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneLoud28: ImageVector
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
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveTo(22.5f, 9.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(14.25f, 26f)
                arcToRelative(4.75f, 4.75f, 0f, false, true, -4.07f, -2.3f)
                lineToRelative(-2f, 1.01f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5f, 24.19f)
                lineTo(3.8f, 23f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -3.17f)
                lineToRelative(7.15f, -14.3f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 4.4f, -0.72f)
                lineToRelative(8.34f, 8.34f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.71f, 4.4f)
                lineToRelative(-3.83f, 1.92f)
                arcToRelative(4.74f, 4.74f, 0f, false, true, -4.4f, 6.53f)
                close()
                moveToRelative(3.05f, -5.86f)
                lineToRelative(-5.77f, 2.89f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 5.78f, -2.89f)
                close()
            }
        }.build()
        return _MegaphoneLoud28!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud28: ImageVector? = null
