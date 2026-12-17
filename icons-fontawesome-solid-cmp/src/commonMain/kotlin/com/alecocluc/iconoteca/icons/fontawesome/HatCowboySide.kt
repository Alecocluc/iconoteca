package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HatCowboySide: ImageVector
    get() {
        if (_HatCowboySide != null) {
            return _HatCowboySide!!
        }
        _HatCowboySide = ImageVector.Builder(
            name = "HatCowboySide",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(640f, 388.3f)
                curveToRelative(0f, 16.9f, -7.1f, 32.2f, -18.4f, 43.1f)
                lineToRelative(-35f, -23.3f)
                lineToRelative(-292.7f, -195.1f)
                curveToRelative(-36.1f, -24.1f, -78.6f, -36.9f, -122f, -36.9f)
                lineToRelative(-3.9f, 0f)
                curveToRelative(-2.7f, 0f, -5.4f, 0f, -8f, 0.1f)
                lineToRelative(22.2f, -100f)
                curveToRelative(5.7f, -25.8f, 28.6f, -44.1f, 55f, -44.1f)
                curveToRelative(12.2f, 0f, 24.1f, 4f, 33.8f, 11.3f)
                lineToRelative(4.7f, 3.5f)
                curveToRelative(26.3f, 19.7f, 62.4f, 19.7f, 88.6f, 0f)
                lineToRelative(4.7f, -3.5f)
                curveToRelative(9.8f, -7.3f, 21.6f, -11.3f, 33.8f, -11.3f)
                curveToRelative(26.4f, 0f, 49.3f, 18.3f, 55f, 44.1f)
                lineToRelative(33f, 148.5f)
                curveTo(574.5f, 232.3f, 640f, 302.6f, 640f, 388.3f)
                close()
                moveTo(171.9f, 224f)
                curveToRelative(33.9f, 0f, 67.1f, 10f, 95.4f, 28.9f)
                lineTo(560f, 448f)
                lineTo(56f, 448f)
                curveToRelative(-30.9f, 0f, -56f, -25.1f, -56f, -56f)
                curveToRelative(0f, -92.8f, 75.2f, -168f, 168f, -168f)
                lineToRelative(3.9f, 0f)
                close()
            }
        }.build()
        return _HatCowboySide!!
    }

@Suppress("ObjectPropertyName")
private var _HatCowboySide: ImageVector? = null
