package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CartFlatbedSuitcase: ImageVector
    get() {
        if (_CartFlatbedSuitcase != null) {
            return _CartFlatbedSuitcase!!
        }
        _CartFlatbedSuitcase = ImageVector.Builder(
            name = "CartFlatbedSuitcase",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                curveTo(0f, 14.3f, 14.3f, 0f, 32f, 0f)
                lineTo(48f, 0f)
                curveToRelative(44.2f, 0f, 80f, 35.8f, 80f, 80f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(400f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-34.7f, 0f)
                curveToRelative(1.8f, 5f, 2.7f, 10.4f, 2.7f, 16f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                reflectiveCurveToRelative(-48f, -21.5f, -48f, -48f)
                curveToRelative(0f, -5.6f, 1f, -11f, 2.7f, -16f)
                lineToRelative(-197.5f, 0f)
                curveToRelative(1.8f, 5f, 2.7f, 10.4f, 2.7f, 16f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                reflectiveCurveToRelative(-48f, -21.5f, -48f, -48f)
                curveToRelative(0f, -6f, 1.1f, -11.7f, 3.1f, -17f)
                curveToRelative(-38.1f, -6.2f, -67.1f, -39.2f, -67.1f, -79f)
                lineTo(64f, 80f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineTo(32f, 64f)
                curveTo(14.3f, 64f, 0f, 49.7f, 0f, 32f)
                close()
                moveTo(176f, 144f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                lineToRelative(64f, 0f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 24f)
                lineToRelative(32f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-240f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -144f)
                close()
                moveTo(384f, 96f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -4.4f, -3.6f, -8f, -8f, -8f)
                lineToRelative(-64f, 0f)
                curveToRelative(-4.4f, 0f, -8f, 3.6f, -8f, 8f)
                lineToRelative(0f, 24f)
                lineToRelative(80f, 0f)
                close()
            }
        }.build()
        return _CartFlatbedSuitcase!!
    }

@Suppress("ObjectPropertyName")
private var _CartFlatbedSuitcase: ImageVector? = null
