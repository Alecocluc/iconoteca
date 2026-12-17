package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandPointing: ImageVector
    get() {
        if (_HandPointing != null) {
            return _HandPointing!!
        }
        _HandPointing = ImageVector.Builder(
            name = "HandPointing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 116f)
                verticalLineToRelative(36f)
                arcToRelative(80f, 80f, 0f, false, true, -80f, 80f)
                curveToRelative(-44.18f, 0f, -55.81f, -24f, -93.32f, -90f)
                arcToRelative(20f, 20f, 0f, false, true, 34.64f, -20f)
                lineTo(88f, 152f)
                verticalLineTo(44f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 88f)
                arcToRelative(27.86f, 27.86f, 0f, false, false, -13.35f, 3.39f)
                arcTo(28f, 28f, 0f, false, false, 136f, 74.7f)
                verticalLineTo(44f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineToRelative(80f)
                lineToRelative(-3.82f, -6.13f)
                arcTo(28f, 28f, 0f, false, false, 27.73f, 146f)
                lineToRelative(4.67f, 8.23f)
                curveTo(66.81f, 214.89f, 81.05f, 240f, 128f, 240f)
                arcToRelative(88.1f, 88.1f, 0f, false, false, 88f, -88f)
                verticalLineTo(116f)
                arcTo(28f, 28f, 0f, false, false, 188f, 88f)
                close()
                moveToRelative(12f, 64f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, 72f)
                curveToRelative(-37.63f, 0f, -47.84f, -18f, -81.68f, -77.68f)
                lineToRelative(-4.69f, -8.27f)
                lineToRelative(0f, -0.05f)
                arcTo(12f, 12f, 0f, false, true, 46f, 121.61f)
                arcToRelative(11.88f, 11.88f, 0f, false, true, 6f, -1.6f)
                arcToRelative(12f, 12f, 0f, false, true, 10.41f, 6f)
                arcToRelative(1.76f, 1.76f, 0f, false, false, 0.14f, 0.23f)
                lineToRelative(18.67f, 30f)
                arcTo(8f, 8f, 0f, false, false, 96f, 152f)
                verticalLineTo(44f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _HandPointing!!
    }

@Suppress("ObjectPropertyName")
private var _HandPointing: ImageVector? = null
