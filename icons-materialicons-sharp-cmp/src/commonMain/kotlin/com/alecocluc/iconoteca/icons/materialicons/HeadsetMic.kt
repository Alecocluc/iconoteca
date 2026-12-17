package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.HeadsetMic: ImageVector
    get() {
        if (_HeadsetMic != null) {
            return _HeadsetMic!!
        }
        _HeadsetMic = ImageVector.Builder(
            name = "HeadsetMic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.4f, 1.02f)
                curveTo(6.62f, 1.33f, 3f, 5.51f, 3f, 10.31f)
                verticalLineTo(20f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-8f)
                horizontalLineTo(5f)
                verticalLineToRelative(-1.71f)
                curveTo(5f, 6.45f, 7.96f, 3.11f, 11.79f, 3f)
                arcTo(6.999f, 6.999f, 0f, false, true, 19f, 10f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(9f)
                verticalLineTo(10f)
                curveToRelative(0f, -5.17f, -4.36f, -9.32f, -9.6f, -8.98f)
                close()
            }
        }.build()
        return _HeadsetMic!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetMic: ImageVector? = null
