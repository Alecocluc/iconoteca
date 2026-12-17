package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandTap: ImageVector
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
                moveTo(52f, 76f)
                arcToRelative(56f, 56f, 0f, false, true, 112f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(48f, 48f, 0f, false, false, -96f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(136f, 48f)
                arcToRelative(23.88f, 23.88f, 0f, false, false, -16.07f, 6.19f)
                arcTo(24f, 24f, 0f, false, false, 132f, 114.13f)
                verticalLineTo(76f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                verticalLineToRelative(94f)
                lineTo(72.74f, 151.94f)
                arcTo(24f, 24f, 0f, false, false, 31.22f, 176f)
                lineToRelative(29.32f, 50f)
                arcToRelative(4f, 4f, 0f, false, false, 6.9f, -4f)
                lineTo(38.13f, 172f)
                arcToRelative(16f, 16f, 0f, false, true, 27.72f, -16f)
                lineToRelative(0.07f, 0.12f)
                lineToRelative(18.68f, 30f)
                arcTo(4f, 4f, 0f, false, false, 92f, 184f)
                verticalLineTo(76f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(132f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(16f, 16f, 0f, false, true, 32f, 0f)
                verticalLineToRelative(36f)
                curveToRelative(0f, 22.66f, -7.51f, 38.06f, -7.58f, 38.21f)
                arcToRelative(4f, 4f, 0f, false, false, 1.79f, 5.37f)
                arcTo(4.05f, 4.05f, 0f, false, false, 200f, 228f)
                arcToRelative(4f, 4f, 0f, false, false, 3.58f, -2.21f)
                curveToRelative(0.34f, -0.69f, 8.42f, -17.13f, 8.42f, -41.79f)
                verticalLineTo(148f)
                arcTo(24f, 24f, 0f, false, false, 188f, 124f)
                close()
            }
        }.build()
        return _HandTap!!
    }

@Suppress("ObjectPropertyName")
private var _HandTap: ImageVector? = null
