package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Clipboard: ImageVector
    get() {
        if (_Clipboard != null) {
            return _Clipboard!!
        }
        _Clipboard = ImageVector.Builder(
            name = "Clipboard",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 96f)
                lineToRelative(-80f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                close()
                moveToRelative(0f, 48f)
                curveToRelative(37.1f, 0f, 67.6f, -28f, 71.6f, -64f)
                lineTo(320f, 80f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(64f, 464f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineTo(48f, 96f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(16.4f, 0f)
                curveToRelative(4f, 36f, 34.5f, 64f, 71.6f, 64f)
                lineToRelative(80f, 0f)
                close()
                moveTo(291.9f, 32f)
                curveTo(279f, 12.7f, 257f, 0f, 232f, 0f)
                lineTo(152f, 0f)
                curveToRelative(-25f, 0f, -47f, 12.7f, -59.9f, 32f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -352f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-28.1f, 0f)
                close()
            }
        }.build()
        return _Clipboard!!
    }

@Suppress("ObjectPropertyName")
private var _Clipboard: ImageVector? = null
