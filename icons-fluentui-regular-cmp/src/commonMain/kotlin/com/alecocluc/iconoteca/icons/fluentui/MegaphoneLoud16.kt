package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MegaphoneLoud16: ImageVector
    get() {
        if (_MegaphoneLoud16 != null) {
            return _MegaphoneLoud16!!
        }
        _MegaphoneLoud16 = ImageVector.Builder(
            name = "MegaphoneLoud16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.87f, 1.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.37f, 0.6f)
                lineToRelative(-0.25f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.97f, -0.24f)
                lineToRelative(0.24f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.61f, -0.36f)
                close()
                moveToRelative(2.98f, 1.13f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-1f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(1f, -1f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
                moveTo(6.28f, 13.03f)
                arcToRelative(2f, 2f, 0f, false, false, 3.63f, -1.6f)
                lineToRelative(-3.63f, 1.6f)
                close()
                moveToRelative(-0.92f, 0.4f)
                lineToRelative(-1f, 0.45f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -1.55f, -0.29f)
                lineToRelative(-0.4f, -0.4f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, -0.3f, -1.55f)
                lineTo(6f, 2.84f)
                arcToRelative(1.4f, 1.4f, 0f, false, true, 2.27f, -0.43f)
                lineToRelative(5.33f, 5.31f)
                curveToRelative(0.7f, 0.7f, 0.48f, 1.87f, -0.42f, 2.27f)
                lineToRelative(-2.34f, 1.03f)
                arcToRelative(3f, 3f, 0f, false, true, -5.47f, 2.42f)
                close()
                moveTo(14.5f, 5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                close()
                moveTo(6.9f, 3.24f)
                lineToRelative(-3.87f, 8.8f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, 0.09f, 0.44f)
                lineToRelative(0.4f, 0.4f)
                curveToRelative(0.11f, 0.12f, 0.29f, 0.15f, 0.44f, 0.09f)
                lineToRelative(8.8f, -3.9f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, 0.12f, -0.64f)
                lineTo(7.55f, 3.12f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.65f, 0.12f)
                close()
            }
        }.build()
        return _MegaphoneLoud16!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud16: ImageVector? = null
