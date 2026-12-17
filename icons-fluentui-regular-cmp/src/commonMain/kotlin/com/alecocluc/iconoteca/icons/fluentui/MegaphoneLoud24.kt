package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MegaphoneLoud24: ImageVector
    get() {
        if (_MegaphoneLoud24 != null) {
            return _MegaphoneLoud24!!
        }
        _MegaphoneLoud24 = ImageVector.Builder(
            name = "MegaphoneLoud24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.21f, 2.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.42f, -0.48f)
                lineToRelative(-0.75f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.42f, 0.48f)
                lineToRelative(0.75f, -2.25f)
                close()
                moveToRelative(4.57f, -0.02f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                close()
                moveToRelative(-12.7f, 2.1f)
                arcToRelative(2.33f, 2.33f, 0f, false, true, 3.8f, -0.58f)
                lineToRelative(7f, 7.5f)
                curveToRelative(1.09f, 1.18f, 0.7f, 3.07f, -0.76f, 3.72f)
                lineToRelative(-3.42f, 1.51f)
                arcTo(3.99f, 3.99f, 0f, false, true, 12f, 22f)
                arcToRelative(4f, 4f, 0f, false, true, -3.61f, -2.29f)
                lineToRelative(-1.42f, 0.63f)
                arcTo(1.8f, 1.8f, 0f, false, true, 5f, 20.01f)
                lineToRelative(-1.43f, -1.36f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, -0.4f, -2.1f)
                lineToRelative(5.9f, -12.23f)
                close()
                moveToRelative(0.68f, 14.79f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 4.57f, -2.03f)
                lineToRelative(-4.57f, 2.03f)
                close()
                moveToRelative(2.01f, -14.35f)
                arcToRelative(0.83f, 0.83f, 0f, false, false, -1.34f, 0.2f)
                lineToRelative(-5.9f, 12.25f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, 0.06f, 0.35f)
                lineToRelative(1.44f, 1.36f)
                curveToRelative(0.1f, 0.08f, 0.22f, 0.1f, 0.33f, 0.05f)
                lineToRelative(12.15f, -5.38f)
                curveToRelative(0.52f, -0.23f, 0.66f, -0.9f, 0.27f, -1.32f)
                lineToRelative(-7f, -7.5f)
                close()
                moveTo(19f, 8.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _MegaphoneLoud24!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneLoud24: ImageVector? = null
