package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SsidChart: ImageVector
    get() {
        if (_SsidChart != null) {
            return _SsidChart!!
        }
        _SsidChart = ImageVector.Builder(
            name = "SsidChart",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 9.03f)
                arcToRelative(1f, 1f, 0f, false, true, 0.41f, -0.81f)
                lineTo(7.14f, 5.5f)
                curveToRelative(0.4f, -0.29f, 0.95f, -0.25f, 1.3f, 0.1f)
                lineToRelative(3.78f, 3.78f)
                lineToRelative(7.2f, -5.23f)
                curveToRelative(0.65f, -0.48f, 1.58f, -0.01f, 1.58f, 0.81f)
                arcToRelative(1f, 1f, 0f, false, true, -0.41f, 0.81f)
                lineToRelative(-7.9f, 5.73f)
                curveToRelative(-0.4f, 0.29f, -0.95f, 0.25f, -1.29f, -0.1f)
                lineTo(7.62f, 7.62f)
                lineTo(4.59f, 9.84f)
                curveToRelative(-0.66f, 0.48f, -1.59f, 0.01f, -1.59f, -0.81f)
                close()
                moveTo(21f, 16f)
                curveToRelative(0f, -0.55f, -0.45f, -1f, -1f, -1f)
                horizontalLineToRelative(-3.35f)
                curveToRelative(-0.23f, 0f, -0.45f, 0.08f, -0.62f, 0.22f)
                lineToRelative(-3.9f, 3.12f)
                lineToRelative(-5.53f, -5.35f)
                arcToRelative(0.987f, 0.987f, 0f, false, false, -1.27f, -0.1f)
                lineToRelative(-1.9f, 1.35f)
                curveToRelative(-0.27f, 0.19f, -0.43f, 0.5f, -0.43f, 0.82f)
                curveToRelative(0f, 0.81f, 0.92f, 1.29f, 1.58f, 0.81f)
                lineTo(5.8f, 15f)
                lineToRelative(5.57f, 5.39f)
                curveToRelative(0.36f, 0.35f, 0.93f, 0.38f, 1.32f, 0.06f)
                lineTo(17f, 17f)
                horizontalLineToRelative(3f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                close()
            }
        }.build()
        return _SsidChart!!
    }

@Suppress("ObjectPropertyName")
private var _SsidChart: ImageVector? = null
