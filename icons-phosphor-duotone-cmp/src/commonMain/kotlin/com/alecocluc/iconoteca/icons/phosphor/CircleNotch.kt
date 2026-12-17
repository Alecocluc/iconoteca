package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CircleNotch: ImageVector
    get() {
        if (_CircleNotch != null) {
            return _CircleNotch!!
        }
        _CircleNotch = ImageVector.Builder(
            name = "CircleNotch",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 128f)
                arcToRelative(104f, 104f, 0f, false, true, -208f, 0f)
                curveToRelative(0f, -41f, 23.81f, -78.36f, 60.66f, -95.27f)
                arcToRelative(8f, 8f, 0f, false, true, 6.68f, 14.54f)
                curveTo(60.15f, 61.59f, 40f, 93.27f, 40f, 128f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                curveToRelative(0f, -34.73f, -20.15f, -66.41f, -51.34f, -80.73f)
                arcToRelative(8f, 8f, 0f, false, true, 6.68f, -14.54f)
                curveTo(208.19f, 49.64f, 232f, 87f, 232f, 128f)
                close()
            }
        }.build()
        return _CircleNotch!!
    }

@Suppress("ObjectPropertyName")
private var _CircleNotch: ImageVector? = null
