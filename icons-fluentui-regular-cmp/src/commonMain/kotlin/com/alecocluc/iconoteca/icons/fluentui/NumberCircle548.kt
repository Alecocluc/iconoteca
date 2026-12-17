package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle548: ImageVector
    get() {
        if (_NumberCircle548 != null) {
            return _NumberCircle548!!
        }
        _NumberCircle548 = ImageVector.Builder(
            name = "NumberCircle548",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(28.75f, 16.5f)
                horizontalLineToRelative(-6.83f)
                lineToRelative(-0.33f, 4.98f)
                horizontalLineToRelative(0.66f)
                curveToRelative(1.02f, -0.01f, 2.32f, 0f, 2.94f, 0.09f)
                arcToRelative(6.75f, 6.75f, 0f, true, true, -6.6f, 10.37f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.1f, -1.37f)
                arcToRelative(4.24f, 4.24f, 0f, false, false, 7.77f, -1.73f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -3.62f, -4.8f)
                curveToRelative(-0.4f, -0.05f, -1.48f, -0.07f, -2.58f, -0.07f)
                arcToRelative(114.31f, 114.31f, 0f, false, false, -1.82f, 0.03f)
                horizontalLineToRelative(-0.16f)
                arcTo(1.25f, 1.25f, 0f, false, true, 19f, 22.67f)
                lineToRelative(0.5f, -7.5f)
                curveToRelative(0.05f, -0.66f, 0.59f, -1.17f, 1.25f, -1.17f)
                horizontalLineToRelative(8f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.5f)
                close()
                moveTo(24f, 4f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -40f)
                close()
                moveTo(6.5f, 24f)
                arcToRelative(17.5f, 17.5f, 0f, true, true, 35f, 0f)
                arcToRelative(17.5f, 17.5f, 0f, false, true, -35f, 0f)
                close()
            }
        }.build()
        return _NumberCircle548!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle548: ImageVector? = null
