package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PersonSimpleThrow: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(152f, 56f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 152f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 88f)
                arcTo(32f, 32f, 0f, true, false, 96f, 56f)
                arcTo(32f, 32f, 0f, false, false, 128f, 88f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 128f, 40f)
                close()
                moveTo(48f, 96f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 48f, 96f)
                close()
                moveToRelative(174.24f, 14.61f)
                arcTo(8f, 8f, 0f, false, true, 211f, 111.87f)
                curveToRelative(-1.15f, -0.89f, -23.71f, -17.7f, -59.32f, 0.61f)
                arcToRelative(214.93f, 214.93f, 0f, false, true, -3f, 30.35f)
                lineToRelative(32.43f, 27f)
                arcToRelative(8f, 8f, 0f, false, true, 2.47f, 8.68f)
                lineToRelative(-16f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -15.18f, -5.06f)
                lineToRelative(14.27f, -42.82f)
                lineToRelative(-22.08f, -18.4f)
                arcToRelative(141.86f, 141.86f, 0f, false, true, -5.1f, 14.33f)
                curveToRelative(-13.75f, 32.74f, -38.38f, 54.63f, -73.2f, 65.08f)
                arcToRelative(8f, 8f, 0f, false, true, -4.6f, -15.32f)
                curveToRelative(60.68f, -18.21f, 71.14f, -72.22f, 73.42f, -101.65f)
                curveTo(108f, 139.88f, 86.57f, 144f, 72.36f, 144f)
                arcToRelative(59.59f, 59.59f, 0f, false, true, -19.67f, -3.27f)
                arcTo(8f, 8f, 0f, false, true, 56f, 125.4f)
                arcToRelative(7.82f, 7.82f, 0f, false, true, 3.31f, 0.73f)
                reflectiveCurveToRelative(26.76f, 10.68f, 72.19f, -20.2f)
                curveToRelative(52.29f, -35.54f, 88f, -7.77f, 89.51f, -6.57f)
                arcTo(8f, 8f, 0f, false, true, 222.24f, 110.61f)
                close()
            }
        }.build()
        return _PersonSimpleThrow!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleThrow: ImageVector? = null
