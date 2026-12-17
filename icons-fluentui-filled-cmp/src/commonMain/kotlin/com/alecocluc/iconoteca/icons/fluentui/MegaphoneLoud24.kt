package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MegaphoneLoud24: ImageVector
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
                moveToRelative(-8.9f, 1.52f)
                arcToRelative(2.33f, 2.33f, 0f, false, false, -3.8f, 0.58f)
                lineToRelative(-5.9f, 12.24f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, 0.39f, 2.09f)
                lineTo(5f, 20.01f)
                curveToRelative(0.53f, 0.5f, 1.3f, 0.63f, 1.97f, 0.33f)
                lineToRelative(1.42f, -0.63f)
                arcToRelative(4f, 4f, 0f, false, false, 7.3f, -3.24f)
                lineToRelative(3.43f, -1.51f)
                arcToRelative(2.33f, 2.33f, 0f, false, false, 0.76f, -3.71f)
                lineToRelative(-7f, -7.5f)
                close()
                moveToRelative(1.45f, 13.34f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -4.57f, 2.03f)
                lineToRelative(4.57f, -2.03f)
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
