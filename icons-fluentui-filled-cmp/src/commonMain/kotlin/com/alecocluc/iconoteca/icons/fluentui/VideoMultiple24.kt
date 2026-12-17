package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.VideoMultiple24: ImageVector
    get() {
        if (_VideoMultiple24 != null) {
            return _VideoMultiple24!!
        }
        _VideoMultiple24 = ImageVector.Builder(
            name = "VideoMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.75f, 5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.5f, 8.25f)
                verticalLineToRelative(5.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-5.5f)
                curveTo(16f, 6.45f, 14.54f, 5f, 12.75f, 5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(3.51f, 8f)
                lineToRelative(-0.01f, 0.25f)
                verticalLineToRelative(5.5f)
                curveTo(3.5f, 16.1f, 5.4f, 18f, 7.75f, 18f)
                horizontalLineToRelative(5.24f)
                curveToRelative(-0.57f, 0.9f, -1.59f, 1.5f, -2.74f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcTo(5.75f, 5.75f, 0f, false, true, 2f, 13.75f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.15f, 0.6f, -2.17f, 1.5f, -2.74f)
                close()
                moveTo(22f, 7.76f)
                curveToRelative(0f, -1.41f, -1.6f, -2.24f, -2.76f, -1.43f)
                lineTo(17f, 7.89f)
                verticalLineToRelative(6.22f)
                lineToRelative(2.25f, 1.57f)
                arcTo(1.75f, 1.75f, 0f, false, false, 22f, 14.25f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _VideoMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _VideoMultiple24: ImageVector? = null
