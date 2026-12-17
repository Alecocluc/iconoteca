package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Zulip: ImageVector
    get() {
        if (_Zulip != null) {
            return _Zulip!!
        }
        _Zulip = ImageVector.Builder(
            name = "Zulip",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(424f, 99f)
                curveToRelative(0f, 22.6f, -10.1f, 42.6f, -25.5f, 54.8f)
                lineTo(249.3f, 287.7f)
                curveToRelative(-2.8f, 2.4f, -6.4f, -1.5f, -4.4f, -4.7f)
                lineToRelative(54.7f, -110.1f)
                curveToRelative(1.5f, -3.1f, -0.5f, -6.9f, -3.6f, -6.9f)
                lineTo(83.8f, 166f)
                curveTo(50.9f, 166f, 24f, 135.9f, 24f, 99f)
                curveTo(24f, 62.1f, 50.9f, 32f, 83.8f, 32f)
                lineToRelative(280.4f, 0f)
                curveTo(397.1f, 32f, 424f, 62.1f, 424f, 99f)
                close()
                moveTo(83.8f, 480f)
                lineToRelative(280.4f, 0f)
                curveToRelative(32.9f, 0f, 59.8f, -30.2f, 59.8f, -67f)
                reflectiveCurveToRelative(-26.9f, -67f, -59.8f, -67f)
                lineToRelative(-212.3f, 0f)
                curveToRelative(-3.1f, 0f, -5.1f, -3.8f, -3.6f, -6.9f)
                lineTo(203.1f, 229f)
                curveToRelative(2f, -3.2f, -1.6f, -7.1f, -4.4f, -4.7f)
                lineTo(49.5f, 358.2f)
                curveTo(34.1f, 370.4f, 24f, 390.4f, 24f, 413f)
                curveTo(24f, 449.8f, 50.9f, 480f, 83.8f, 480f)
                close()
            }
        }.build()
        return _Zulip!!
    }

@Suppress("ObjectPropertyName")
private var _Zulip: ImageVector? = null
