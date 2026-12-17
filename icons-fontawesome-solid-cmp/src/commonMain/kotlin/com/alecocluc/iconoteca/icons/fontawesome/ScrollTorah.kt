package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ScrollTorah: ImageVector
    get() {
        if (_ScrollTorah != null) {
            return _ScrollTorah!!
        }
        _ScrollTorah = ImageVector.Builder(
            name = "ScrollTorah",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 48f)
                curveTo(0f, 21.5f, 21.5f, 0f, 48f, 0f)
                curveTo(68.9f, 0f, 86.7f, 13.4f, 93.3f, 32f)
                lineToRelative(389.5f, 0f)
                curveToRelative(6.6f, -18.6f, 24.4f, -32f, 45.3f, -32f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 416f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                curveToRelative(-20.9f, 0f, -38.7f, -13.4f, -45.3f, -32f)
                lineTo(93.3f, 480f)
                curveToRelative(-6.6f, 18.6f, -24.4f, 32f, -45.3f, 32f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineTo(0f, 48f)
                close()
                moveTo(177.9f, 301f)
                curveToRelative(-1.2f, 2f, -1.9f, 4.2f, -1.9f, 6.6f)
                curveToRelative(0f, 6.9f, 5.6f, 12.5f, 12.5f, 12.5f)
                lineToRelative(56.9f, 0f)
                lineToRelative(30.5f, 49.2f)
                curveToRelative(2.6f, 4.2f, 7.2f, 6.8f, 12.2f, 6.8f)
                reflectiveCurveToRelative(9.6f, -2.6f, 12.2f, -6.8f)
                lineToRelative(30.5f, -49.2f)
                lineToRelative(56.9f, 0f)
                curveToRelative(6.9f, 0f, 12.5f, -5.6f, 12.5f, -12.5f)
                curveToRelative(0f, -2.3f, -0.6f, -4.6f, -1.9f, -6.6f)
                lineToRelative(-27.8f, -45f)
                lineToRelative(27.8f, -45f)
                curveToRelative(1.2f, -2f, 1.9f, -4.2f, 1.9f, -6.6f)
                curveToRelative(0f, -6.9f, -5.6f, -12.5f, -12.5f, -12.5f)
                lineToRelative(-56.9f, 0f)
                lineToRelative(-30.5f, -49.2f)
                curveToRelative(-2.6f, -4.2f, -7.2f, -6.8f, -12.2f, -6.8f)
                reflectiveCurveToRelative(-9.6f, 2.6f, -12.2f, 6.8f)
                lineToRelative(-30.5f, 49.2f)
                lineToRelative(-56.9f, 0f)
                curveToRelative(-6.9f, 0f, -12.5f, 5.6f, -12.5f, 12.5f)
                curveToRelative(0f, 2.3f, 0.6f, 4.6f, 1.9f, 6.6f)
                lineToRelative(27.8f, 45f)
                lineToRelative(-27.8f, 45f)
                close()
            }
        }.build()
        return _ScrollTorah!!
    }

@Suppress("ObjectPropertyName")
private var _ScrollTorah: ImageVector? = null
