package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandTap: ImageVector
    get() {
        if (_HandTap != null) {
            return _HandTap!!
        }
        _HandTap = ImageVector.Builder(
            name = "HandTap",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 148f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 24f, -8f, 40f, -8f, 40f)
                horizontalLineTo(64f)
                lineTo(34.68f, 174f)
                arcToRelative(20f, 20f, 0f, false, true, 34.64f, -20f)
                lineTo(88f, 184f)
                verticalLineTo(76f)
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
                moveTo(48f, 76f)
                arcToRelative(60f, 60f, 0f, false, true, 120f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(140f, 44f)
                arcToRelative(27.9f, 27.9f, 0f, false, false, -13.36f, 3.39f)
                arcTo(28f, 28f, 0f, false, false, 136f, 106.7f)
                verticalLineTo(76f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineToRelative(80f)
                lineToRelative(-3.82f, -6.13f)
                arcToRelative(28f, 28f, 0f, false, false, -48.41f, 28.17f)
                lineToRelative(29.32f, 50f)
                arcTo(8f, 8f, 0f, true, false, 70.89f, 220f)
                lineTo(41.6f, 170f)
                arcToRelative(12f, 12f, 0f, true, true, 20.78f, -12f)
                lineToRelative(0.14f, 0.23f)
                lineToRelative(18.68f, 30f)
                arcTo(8f, 8f, 0f, false, false, 96f, 184f)
                verticalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(132f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 21.61f, -7.1f, 36.3f, -7.16f, 36.42f)
                arcToRelative(8f, 8f, 0f, false, false, 3.58f, 10.73f)
                arcTo(7.9f, 7.9f, 0f, false, false, 200f, 232f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, -4.42f)
                curveToRelative(0.37f, -0.73f, 8.85f, -18f, 8.85f, -43.58f)
                verticalLineTo(148f)
                arcTo(28f, 28f, 0f, false, false, 188f, 120f)
                close()
            }
        }.build()
        return _HandTap!!
    }

@Suppress("ObjectPropertyName")
private var _HandTap: ImageVector? = null
