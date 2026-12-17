package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PersonSimpleWalk: ImageVector
    get() {
        if (_PersonSimpleWalk != null) {
            return _PersonSimpleWalk!!
        }
        _PersonSimpleWalk = ImageVector.Builder(
            name = "PersonSimpleWalk",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(176f, 48f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 176f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(152f, 80f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 152f, 80f)
                close()
                moveToRelative(0f, -48f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 152f, 32f)
                close()
                moveToRelative(64f, 112f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                curveToRelative(-35.31f, 0f, -52.95f, -17.81f, -67.12f, -32.12f)
                curveToRelative(-2.74f, -2.77f, -5.36f, -5.4f, -8f, -7.84f)
                lineToRelative(-13.43f, 30.88f)
                lineToRelative(37.2f, 26.57f)
                arcTo(8f, 8f, 0f, false, true, 160f, 176f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(180.12f)
                lineToRelative(-31.07f, -22.2f)
                lineTo(79.34f, 235.19f)
                arcTo(8f, 8f, 0f, false, true, 72f, 240f)
                arcToRelative(7.84f, 7.84f, 0f, false, true, -3.19f, -0.67f)
                arcToRelative(8f, 8f, 0f, false, true, -4.15f, -10.52f)
                lineToRelative(54.08f, -124.37f)
                curveToRelative(-9.31f, -1.65f, -20.92f, 1.2f, -34.7f, 8.58f)
                arcToRelative(163.88f, 163.88f, 0f, false, false, -30.57f, 21.77f)
                arcToRelative(8f, 8f, 0f, false, true, -10.95f, -11.66f)
                curveToRelative(2.5f, -2.35f, 61.69f, -57.22f, 98.72f, -25.08f)
                curveToRelative(3.83f, 3.32f, 7.48f, 7f, 11f, 10.58f)
                curveTo(166.19f, 122.7f, 179.36f, 136f, 208f, 136f)
                arcTo(8f, 8f, 0f, false, true, 216f, 144f)
                close()
            }
        }.build()
        return _PersonSimpleWalk!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleWalk: ImageVector? = null
