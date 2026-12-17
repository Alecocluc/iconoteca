package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CreditCardAlt: ImageVector
    get() {
        if (_CreditCardAlt != null) {
            return _CreditCardAlt!!
        }
        _CreditCardAlt = ImageVector.Builder(
            name = "CreditCardAlt",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 112f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                lineToRelative(-416f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(384f, 0f)
                close()
                moveToRelative(16f, 112f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineTo(64f, 400f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -160f)
                lineToRelative(416f, 0f)
                close()
                moveTo(64f, 64f)
                curveTo(28.7f, 64f, 0f, 92.7f, 0f, 128f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 64f)
                close()
                moveTo(80f, 344f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
                moveToRelative(144f, 0f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(64f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-64f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
            }
        }.build()
        return _CreditCardAlt!!
    }

@Suppress("ObjectPropertyName")
private var _CreditCardAlt: ImageVector? = null
