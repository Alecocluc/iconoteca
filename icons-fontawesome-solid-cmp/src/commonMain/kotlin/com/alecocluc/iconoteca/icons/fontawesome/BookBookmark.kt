package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BookBookmark: ImageVector
    get() {
        if (_BookBookmark != null) {
            return _BookBookmark!!
        }
        _BookBookmark = ImageVector.Builder(
            name = "BookBookmark",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 512f)
                lineToRelative(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(0f, -66.7f)
                curveToRelative(18.6f, -6.6f, 32f, -24.4f, 32f, -45.3f)
                lineToRelative(0f, -288f)
                curveToRelative(0f, -26.5f, -21.5f, -48f, -48f, -48f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 169.4f)
                curveToRelative(0f, 12.5f, -10.1f, 22.6f, -22.6f, 22.6f)
                curveToRelative(-6f, 0f, -11.8f, -2.4f, -16f, -6.6f)
                lineTo(272f, 144f)
                lineTo(230.6f, 185.4f)
                curveToRelative(-4.2f, 4.2f, -10f, 6.6f, -16f, 6.6f)
                curveToRelative(-12.5f, 0f, -22.6f, -10.1f, -22.6f, -22.6f)
                lineTo(192f, 0f)
                lineTo(96f, 0f)
                curveTo(43f, 0f, 0f, 43f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                close()
                moveTo(64f, 416f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(256f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-256f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
            }
        }.build()
        return _BookBookmark!!
    }

@Suppress("ObjectPropertyName")
private var _BookBookmark: ImageVector? = null
