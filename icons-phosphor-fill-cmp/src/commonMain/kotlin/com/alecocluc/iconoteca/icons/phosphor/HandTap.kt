package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.HandTap: ImageVector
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
            ) {
                moveTo(56f, 64f)
                arcToRelative(48f, 48f, 0f, false, true, 96f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(143.23f, 56f)
                curveToRelative(-8.61f, 0.4f, -15.23f, 7.82f, -15.23f, 16.43f)
                verticalLineToRelative(7.28f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, -7.47f, 8.25f)
                arcToRelative(8f, 8f, 0f, false, true, -8.53f, -8f)
                verticalLineTo(120.45f)
                curveToRelative(0f, -8.61f, -6.62f, -16f, -15.23f, -16.43f)
                arcTo(16f, 16f, 0f, false, false, 136f, 120f)
                verticalLineToRelative(15.73f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, -7.47f, 8.25f)
                arcToRelative(8f, 8f, 0f, false, true, -8.53f, -8f)
                verticalLineTo(64.45f)
                curveToRelative(0f, -8.61f, -6.62f, -16f, -15.23f, -16.43f)
                arcTo(16f, 16f, 0f, false, false, 88f, 64f)
                verticalLineTo(183.74f)
                arcToRelative(8.19f, 8.19f, 0f, false, true, -6.72f, 8.16f)
                lineToRelative(-0.12f, 0f)
                arcToRelative(6.09f, 6.09f, 0f, false, true, -6f, -3.09f)
                lineToRelative(-21f, -36.44f)
                curveToRelative(-4.3f, -7.46f, -13.74f, -10.57f, -21.4f, -6.62f)
                arcTo(16f, 16f, 0f, false, false, 26.15f, 168f)
                lineToRelative(31f, 60.05f)
                arcTo(8f, 8f, 0f, false, false, 64f, 232f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 7.16f, -4.42f)
                curveToRelative(0.36f, -0.72f, 8.84f, -15.06f, 8.84f, -40.65f)
                verticalLineTo(136f)
                arcTo(16f, 16f, 0f, false, false, 199.23f, 120f)
                close()
            }
        }.build()
        return _HandTap!!
    }

@Suppress("ObjectPropertyName")
private var _HandTap: ImageVector? = null
