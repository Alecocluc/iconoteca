package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SdCard: ImageVector
    get() {
        if (_SdCard != null) {
            return _SdCard!!
        }
        _SdCard = ImageVector.Builder(
            name = "SdCard",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 64f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(125.3f, 0f)
                curveTo(108.3f, 0f, 92f, 6.7f, 80f, 18.7f)
                lineTo(18.7f, 80f)
                curveTo(6.7f, 92f, 0f, 108.3f, 0f, 125.3f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(256f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -384f)
                close()
                moveTo(160f, 88f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
                moveToRelative(88f, 0f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
                moveToRelative(88f, 0f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
            }
        }.build()
        return _SdCard!!
    }

@Suppress("ObjectPropertyName")
private var _SdCard: ImageVector? = null
