package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PepperHot: ImageVector
    get() {
        if (_PepperHot != null) {
            return _PepperHot!!
        }
        _PepperHot = ImageVector.Builder(
            name = "PepperHot",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(545f, 65f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                reflectiveCurveToRelative(-24.6f, -9.4f, -33.9f, 0f)
                lineTo(478.9f, 63.2f)
                curveTo(452.3f, 43.6f, 419.5f, 32f, 384f, 32f)
                curveTo(348.9f, 32f, 316.5f, 43.3f, 290.1f, 62.4f)
                curveTo(274.1f, 74.1f, 284.2f, 96f, 304f, 96f)
                lineToRelative(24f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 80f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(80f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 19.8f, 21.9f, 29.9f, 33.6f, 13.9f)
                curveToRelative(19.1f, -26.4f, 30.4f, -58.8f, 30.4f, -93.9f)
                curveToRelative(0f, -35.5f, -11.6f, -68.3f, -31.2f, -94.9f)
                lineTo(545f, 65f)
                close()
                moveTo(270f, 135.5f)
                lineToRelative(-159.6f, 228f)
                curveTo(101.3f, 376.4f, 86.7f, 384f, 71f, 384f)
                lineToRelative(-7f, 0f)
                curveToRelative(-26.5f, 0f, -48f, 21.5f, -48f, 48f)
                reflectiveCurveToRelative(21.5f, 48f, 48f, 48f)
                lineToRelative(27.1f, 0f)
                curveToRelative(65.7f, 0f, 129.7f, -20.2f, 183.5f, -57.8f)
                lineTo(440.5f, 306.1f)
                curveTo(435f, 295.9f, 432f, 284.2f, 432f, 272f)
                lineToRelative(-56f, 0f)
                curveToRelative(-39.8f, 0f, -72f, -32.2f, -72f, -72f)
                lineToRelative(0f, -56f)
                curveToRelative(-12.2f, 0f, -23.9f, -3f, -34f, -8.5f)
                close()
            }
        }.build()
        return _PepperHot!!
    }

@Suppress("ObjectPropertyName")
private var _PepperHot: ImageVector? = null
