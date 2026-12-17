package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonRifle: ImageVector
    get() {
        if (_PersonRifle != null) {
            return _PersonRifle!!
        }
        _PersonRifle = ImageVector.Builder(
            name = "PersonRifle",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416f, 0f)
                lineTo(384f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                reflectiveCurveToRelative(7.2f, 16f, 16f, 16f)
                lineToRelative(0f, 100.3f)
                curveToRelative(-9.6f, 5.5f, -16f, 15.9f, -16f, 27.7f)
                lineToRelative(0f, 32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(16f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(59.5f, 0f)
                curveToRelative(10.4f, 0f, 18f, -9.8f, 15.5f, -19.9f)
                lineToRelative(-23f, -92.1f)
                lineToRelative(44f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, -26.7f)
                lineToRelative(53.1f, -17.7f)
                curveToRelative(6.5f, -2.2f, 10.9f, -8.3f, 10.9f, -15.2f)
                lineToRelative(0f, -84.5f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-16f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 56f)
                lineToRelative(-16f, 5.3f)
                lineToRelative(0f, -109.3f)
                curveToRelative(0f, -11.8f, -6.4f, -22.2f, -16f, -27.7f)
                lineTo(432f, 16f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                close()
                moveTo(224f, 208f)
                curveTo(118f, 208f, 32f, 294f, 32f, 400f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -32.5f, 12.1f, -62.1f, 32f, -84.7f)
                lineToRelative(0f, 196.7f)
                lineToRelative(160f, 0f)
                lineToRelative(0f, -293.1f)
                curveToRelative(-20f, -7.1f, -41.6f, -10.9f, -64f, -10.9f)
                close()
                moveTo(280f, 88f)
                arcToRelative(72f, 72f, 0f, true, false, -144f, 0f)
                arcToRelative(72f, 72f, 0f, true, false, 144f, 0f)
                close()
            }
        }.build()
        return _PersonRifle!!
    }

@Suppress("ObjectPropertyName")
private var _PersonRifle: ImageVector? = null
