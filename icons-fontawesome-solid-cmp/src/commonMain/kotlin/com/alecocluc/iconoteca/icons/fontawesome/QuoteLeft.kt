package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.QuoteLeft: ImageVector
    get() {
        if (_QuoteLeft != null) {
            return _QuoteLeft!!
        }
        _QuoteLeft = ImageVector.Builder(
            name = "QuoteLeft",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 216f)
                curveTo(0f, 149.7f, 53.7f, 96f, 120f, 96f)
                lineToRelative(8f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-8f, 0f)
                curveToRelative(-30.9f, 0f, -56f, 25.1f, -56f, 56f)
                lineToRelative(0f, 8f)
                lineToRelative(64f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-64f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 216f)
                close()
                moveToRelative(256f, 0f)
                curveToRelative(0f, -66.3f, 53.7f, -120f, 120f, -120f)
                lineToRelative(8f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-8f, 0f)
                curveToRelative(-30.9f, 0f, -56f, 25.1f, -56f, 56f)
                lineToRelative(0f, 8f)
                lineToRelative(64f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-64f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -136f)
                close()
            }
        }.build()
        return _QuoteLeft!!
    }

@Suppress("ObjectPropertyName")
private var _QuoteLeft: ImageVector? = null
