package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Goggles: ImageVector
    get() {
        if (_Goggles != null) {
            return _Goggles!!
        }
        _Goggles = ImageVector.Builder(
            name = "Goggles",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 136f)
                arcToRelative(68.07f, 68.07f, 0f, false, false, -68f, -68f)
                horizontalLineTo(72f)
                arcTo(68.07f, 68.07f, 0f, false, false, 4f, 136f)
                arcToRelative(20f, 20f, 0f, false, false, 16.35f, 19.65f)
                curveTo(23.91f, 174.84f, 54.81f, 188f, 72f, 188f)
                arcToRelative(36f, 36f, 0f, false, false, 35.77f, -32f)
                horizontalLineToRelative(40.46f)
                arcTo(36f, 36f, 0f, false, false, 184f, 188f)
                curveToRelative(17.19f, 0f, 48.09f, -13.16f, 51.65f, -32.35f)
                arcTo(20f, 20f, 0f, false, false, 252f, 136f)
                close()
                moveTo(28f, 152f)
                curveToRelative(0f, -7.75f, 7.92f, -15.25f, 17.81f, -20.53f)
                lineToRelative(43f, 42.95f)
                arcTo(27.89f, 27.89f, 0f, false, true, 72f, 180f)
                curveTo(55.45f, 180f, 28f, 166.44f, 28f, 152f)
                close()
                moveToRelative(66.42f, 16.76f)
                lineTo(53.58f, 127.92f)
                curveTo(60f, 125.46f, 66.58f, 124f, 72f, 124f)
                arcToRelative(28f, 28f, 0f, false, true, 22.42f, 44.76f)
                close()
                moveTo(156f, 152f)
                arcToRelative(27.94f, 27.94f, 0f, false, true, 9.42f, -20.92f)
                lineTo(208f, 173.65f)
                curveToRelative(-8f, 3.91f, -17f, 6.35f, -24f, 6.35f)
                arcTo(28f, 28f, 0f, false, true, 156f, 152f)
                close()
                moveToRelative(59.2f, 17.55f)
                lineToRelative(-42.95f, -43f)
                arcTo(27.86f, 27.86f, 0f, false, true, 184f, 124f)
                curveToRelative(16.55f, 0f, 44f, 13.56f, 44f, 28f)
                curveTo(228f, 158.39f, 222.62f, 164.6f, 215.2f, 169.55f)
                close()
                moveToRelative(20.26f, -22.06f)
                curveTo(231.15f, 128.77f, 200.93f, 116f, 184f, 116f)
                arcToRelative(36f, 36f, 0f, false, false, -35.77f, 32f)
                horizontalLineTo(107.77f)
                arcTo(36f, 36f, 0f, false, false, 72f, 116f)
                curveToRelative(-16.93f, 0f, -47.15f, 12.77f, -51.46f, 31.49f)
                arcTo(12f, 12f, 0f, false, true, 12f, 136f)
                arcTo(60.07f, 60.07f, 0f, false, true, 72f, 76f)
                horizontalLineTo(184f)
                arcToRelative(60.07f, 60.07f, 0f, false, true, 60f, 60f)
                arcTo(12f, 12f, 0f, false, true, 235.46f, 147.49f)
                close()
            }
        }.build()
        return _Goggles!!
    }

@Suppress("ObjectPropertyName")
private var _Goggles: ImageVector? = null
