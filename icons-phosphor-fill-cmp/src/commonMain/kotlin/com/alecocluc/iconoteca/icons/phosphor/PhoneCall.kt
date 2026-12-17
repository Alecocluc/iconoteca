package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.PhoneCall: ImageVector
    get() {
        if (_PhoneCall != null) {
            return _PhoneCall!!
        }
        _PhoneCall = ImageVector.Builder(
            name = "PhoneCall",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152.27f, 37.93f)
                arcToRelative(8f, 8f, 0f, false, true, 9.8f, -5.66f)
                arcToRelative(86.22f, 86.22f, 0f, false, true, 61.66f, 61.66f)
                arcToRelative(8f, 8f, 0f, false, true, -5.66f, 9.8f)
                arcTo(8.23f, 8.23f, 0f, false, true, 216f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, -7.73f, -5.93f)
                arcToRelative(70.35f, 70.35f, 0f, false, false, -50.33f, -50.34f)
                arcTo(8f, 8f, 0f, false, true, 152.27f, 37.93f)
                close()
                moveToRelative(-2.33f, 41.8f)
                curveToRelative(13.79f, 3.68f, 22.65f, 12.55f, 26.33f, 26.34f)
                arcTo(8f, 8f, 0f, false, false, 184f, 112f)
                arcToRelative(8.23f, 8.23f, 0f, false, false, 2.07f, -0.27f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -9.8f)
                curveToRelative(-5.12f, -19.16f, -18.5f, -32.54f, -37.66f, -37.66f)
                arcToRelative(8f, 8f, 0f, true, false, -4.13f, 15.46f)
                close()
                moveToRelative(72.43f, 78.73f)
                lineToRelative(-47.11f, -21.11f)
                lineToRelative(-0.13f, -0.06f)
                arcToRelative(16f, 16f, 0f, false, false, -15.17f, 1.4f)
                arcToRelative(8.12f, 8.12f, 0f, false, false, -0.75f, 0.56f)
                lineTo(134.87f, 160f)
                curveToRelative(-15.42f, -7.49f, -31.34f, -23.29f, -38.83f, -38.51f)
                lineToRelative(20.78f, -24.71f)
                curveToRelative(0.2f, -0.25f, 0.39f, -0.5f, 0.57f, -0.77f)
                arcToRelative(16f, 16f, 0f, false, false, 1.32f, -15.06f)
                lineToRelative(0f, -0.12f)
                lineTo(97.54f, 33.64f)
                arcToRelative(16f, 16f, 0f, false, false, -16.62f, -9.52f)
                arcTo(56.26f, 56.26f, 0f, false, false, 32f, 80f)
                curveToRelative(0f, 79.4f, 64.6f, 144f, 144f, 144f)
                arcToRelative(56.26f, 56.26f, 0f, false, false, 55.88f, -48.92f)
                arcTo(16f, 16f, 0f, false, false, 222.37f, 158.46f)
                close()
            }
        }.build()
        return _PhoneCall!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneCall: ImageVector? = null
