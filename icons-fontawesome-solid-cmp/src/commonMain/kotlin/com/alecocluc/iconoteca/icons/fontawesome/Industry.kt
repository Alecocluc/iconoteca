package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Industry: ImageVector
    get() {
        if (_Industry != null) {
            return _Industry!!
        }
        _Industry = ImageVector.Builder(
            name = "Industry",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                lineTo(0f, 432f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(416f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -279.8f)
                curveToRelative(0f, -18.2f, -19.4f, -29.7f, -35.4f, -21.1f)
                lineToRelative(-156.6f, 84.3f)
                lineToRelative(0f, -63.2f)
                curveToRelative(0f, -18.2f, -19.4f, -29.7f, -35.4f, -21.1f)
                lineTo(128f, 215.4f)
                lineTo(128f, 64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(32f, 32f)
                close()
            }
        }.build()
        return _Industry!!
    }

@Suppress("ObjectPropertyName")
private var _Industry: ImageVector? = null
