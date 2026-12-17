package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PersonSimpleThrow: ImageVector
    get() {
        if (_PersonSimpleThrow != null) {
            return _PersonSimpleThrow!!
        }
        _PersonSimpleThrow = ImageVector.Builder(
            name = "PersonSimpleThrow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 86f)
                arcTo(30f, 30f, 0f, true, false, 98f, 56f)
                arcTo(30f, 30f, 0f, false, false, 128f, 86f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(18f, 18f, 0f, true, true, -18f, 18f)
                arcTo(18f, 18f, 0f, false, true, 128f, 38f)
                close()
                moveTo(50f, 96f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, 14f)
                arcTo(14f, 14f, 0f, false, true, 50f, 96f)
                close()
                moveToRelative(170.68f, 13.35f)
                arcToRelative(6f, 6f, 0f, false, true, -8.41f, 1f)
                curveToRelative(-1.17f, -0.92f, -25.06f, -18.91f, -62.52f, 0.94f)
                arcToRelative(214.64f, 214.64f, 0f, false, true, -3.23f, 32.38f)
                lineToRelative(33.32f, 27.77f)
                arcToRelative(6f, 6f, 0f, false, true, 1.85f, 6.51f)
                lineToRelative(-16f, 48f)
                arcToRelative(6f, 6f, 0f, false, true, -11.38f, -3.8f)
                lineTo(169f, 178f)
                lineToRelative(-25.49f, -21.25f)
                arcToRelative(141f, 141f, 0f, false, true, -5.86f, 17.07f)
                curveTo(124.15f, 206f, 100f, 227.48f, 65.73f, 237.75f)
                arcTo(6.14f, 6.14f, 0f, false, true, 64f, 238f)
                arcToRelative(6f, 6f, 0f, false, true, -1.72f, -11.75f)
                curveToRelative(64.82f, -19.45f, 73.42f, -78.76f, 75.11f, -107.41f)
                curveTo(109f, 137.65f, 86.8f, 142f, 72.39f, 142f)
                curveToRelative(-11.71f, 0f, -18.29f, -2.86f, -18.88f, -3.13f)
                arcToRelative(6f, 6f, 0f, true, true, 5f, -10.92f)
                curveToRelative(0.21f, 0.09f, 27.6f, 11.28f, 74.14f, -20.35f)
                curveToRelative(26.44f, -18f, 48.5f, -19f, 62.36f, -16.67f)
                curveToRelative(15.37f, 2.57f, 24.39f, 9.7f, 24.76f, 10f)
                arcTo(6f, 6f, 0f, false, true, 220.68f, 109.35f)
                close()
            }
        }.build()
        return _PersonSimpleThrow!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleThrow: ImageVector? = null
