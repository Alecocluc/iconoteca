package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Location16: ImageVector
    get() {
        if (_Location16 != null) {
            return _Location16!!
        }
        _Location16 = ImageVector.Builder(
            name = "Location16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                curveToRelative(0f, 2.87f, -3.1f, 6.02f, -4.84f, 7.56f)
                curveToRelative(-0.67f, 0.59f, -1.65f, 0.59f, -2.32f, 0f)
                curveTo(5.1f, 13.02f, 2f, 9.87f, 2f, 7f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                curveToRelative(0f, 1.1f, 0.61f, 2.4f, 1.57f, 3.68f)
                arcToRelative(21.38f, 21.38f, 0f, false, false, 2.93f, 3.13f)
                curveToRelative(0.3f, 0.25f, 0.7f, 0.25f, 1f, 0f)
                curveToRelative(0.84f, -0.75f, 2f, -1.87f, 2.93f, -3.13f)
                curveTo(12.4f, 9.4f, 13f, 8.11f, 13f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
                moveToRelative(0f, 2.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _Location16!!
    }

@Suppress("ObjectPropertyName")
private var _Location16: ImageVector? = null
