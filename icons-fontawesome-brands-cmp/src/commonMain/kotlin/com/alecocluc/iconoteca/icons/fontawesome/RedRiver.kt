package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.RedRiver: ImageVector
    get() {
        if (_RedRiver != null) {
            return _RedRiver!!
        }
        _RedRiver = ImageVector.Builder(
            name = "RedRiver",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(353.2f, 32f)
                lineTo(94.8f, 32f)
                curveTo(42.4f, 32f, 0f, 74.4f, 0f, 126.8f)
                lineTo(0f, 385.2f)
                curveTo(0f, 437.6f, 42.4f, 480f, 94.8f, 480f)
                lineToRelative(258.4f, 0f)
                curveToRelative(52.4f, 0f, 94.8f, -42.4f, 94.8f, -94.8f)
                lineToRelative(0f, -258.4f)
                curveTo(448f, 74.4f, 405.6f, 32f, 353.2f, 32f)
                close()
                moveTo(144.9f, 200.9f)
                lineToRelative(0f, 56.3f)
                curveToRelative(0f, 27f, -21.9f, 48.9f, -48.9f, 48.9f)
                lineToRelative(0f, -154.2f)
                curveToRelative(0f, -13.2f, 10.7f, -23.9f, 23.9f, -23.9f)
                lineToRelative(154.2f, 0f)
                curveToRelative(0f, 27f, -21.9f, 48.9f, -48.9f, 48.9f)
                lineToRelative(-56.3f, 0f)
                curveToRelative(-12.3f, -0.6f, -24.6f, 11.6f, -24f, 24f)
                close()
                moveToRelative(176.3f, 72f)
                lineToRelative(-56.3f, 0f)
                curveToRelative(-12.3f, -0.6f, -24.6f, 11.6f, -24f, 24f)
                lineToRelative(0f, 56.3f)
                curveToRelative(0f, 27f, -21.9f, 48.9f, -48.9f, 48.9f)
                lineToRelative(0f, -154.2f)
                curveToRelative(0f, -13.2f, 10.7f, -23.9f, 23.9f, -23.9f)
                lineToRelative(154.2f, 0f)
                curveToRelative(0f, 27f, -21.9f, 48.9f, -48.9f, 48.9f)
                close()
            }
        }.build()
        return _RedRiver!!
    }

@Suppress("ObjectPropertyName")
private var _RedRiver: ImageVector? = null
