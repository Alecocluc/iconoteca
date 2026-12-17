package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Pinwheel: ImageVector
    get() {
        if (_Pinwheel != null) {
            return _Pinwheel!!
        }
        _Pinwheel = ImageVector.Builder(
            name = "Pinwheel",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(124.88f, 109.74f)
                lineTo(27.15f, 145.33f)
                arcToRelative(52f, 52f, 0f, true, true, 97.73f, -35.59f)
                close()
                moveToRelative(88f, -15.07f)
                lineToRelative(-97.73f, 35.59f)
                arcToRelative(52f, 52f, 0f, true, false, 97.73f, -35.59f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 218.34f)
                lineToRelative(-48.42f, -48.41f)
                curveToRelative(1.1f, -0.33f, 2.19f, -0.68f, 3.27f, -1.07f)
                arcTo(60f, 60f, 0f, false, false, 220.37f, 92f)
                arcToRelative(8f, 8f, 0f, false, false, -10.25f, -4.78f)
                lineToRelative(-44.2f, 16.08f)
                curveToRelative(0.32f, -0.62f, 0.64f, -1.24f, 0.93f, -1.88f)
                arcTo(60f, 60f, 0f, false, false, 92f, 19.65f)
                arcTo(8f, 8f, 0f, false, false, 87.18f, 29.9f)
                lineToRelative(16.08f, 44.2f)
                curveToRelative(-0.62f, -0.32f, -1.24f, -0.64f, -1.88f, -0.93f)
                arcToRelative(60f, 60f, 0f, false, false, -81.73f, 74.89f)
                arcToRelative(8f, 8f, 0f, false, false, 10.25f, 4.78f)
                lineToRelative(44.2f, -16.09f)
                curveToRelative(-0.32f, 0.63f, -0.64f, 1.25f, -0.93f, 1.89f)
                arcToRelative(60f, 60f, 0f, false, false, 74.89f, 81.73f)
                arcToRelative(8f, 8f, 0f, false, false, 4.78f, -10.25f)
                lineToRelative(-16.09f, -44.2f)
                curveToRelative(0.63f, 0.32f, 1.25f, 0.64f, 1.89f, 0.93f)
                arcToRelative(59.87f, 59.87f, 0f, false, false, 22.48f, 5.58f)
                lineToRelative(57.22f, 57.23f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(131.07f, 36.15f)
                arcTo(44f, 44f, 0f, false, true, 134.8f, 114f)
                lineTo(105.19f, 32.63f)
                arcTo(43.63f, 43.63f, 0f, false, true, 131.07f, 36.15f)
                close()
                moveTo(32.63f, 134.82f)
                arcTo(44f, 44f, 0f, false, true, 114f, 105.22f)
                close()
                moveTo(109f, 203.87f)
                arcToRelative(44f, 44f, 0f, false, true, -3.73f, -77.81f)
                lineToRelative(29.6f, 81.33f)
                arcTo(43.6f, 43.6f, 0f, false, true, 109f, 203.87f)
                close()
                moveToRelative(55.56f, -47.38f)
                horizontalLineToRelative(-0.11f)
                arcToRelative(44.14f, 44.14f, 0f, false, true, -38.34f, -21.69f)
                lineToRelative(81.33f, -29.61f)
                arcToRelative(44.06f, 44.06f, 0f, false, true, -42.88f, 51.3f)
                close()
            }
        }.build()
        return _Pinwheel!!
    }

@Suppress("ObjectPropertyName")
private var _Pinwheel: ImageVector? = null
