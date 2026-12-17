package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NyTimesLogo: ImageVector
    get() {
        if (_NyTimesLogo != null) {
            return _NyTimesLogo!!
        }
        _NyTimesLogo = ImageVector.Builder(
            name = "NyTimesLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 140f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 172f, 140f)
                close()
                moveToRelative(14.31f, -40.38f)
                lineTo(119.57f, 68.48f)
                arcTo(76f, 76f, 0f, false, false, 52f, 144f)
                curveToRelative(0f, 1.32f, 0f, 2.64f, 0.1f, 3.95f)
                lineToRelative(74f, -39.48f)
                arcTo(4f, 4f, 0f, false, true, 132f, 112f)
                verticalLineTo(219.88f)
                arcToRelative(75.64f, 75.64f, 0f, false, false, 68.52f, -53.08f)
                arcToRelative(4f, 4f, 0f, true, true, 7.63f, 2.4f)
                arcTo(84f, 84f, 0f, true, true, 57.57f, 98.25f)
                arcTo(32f, 32f, 0f, false, true, 68f, 36f)
                arcToRelative(4f, 4f, 0f, false, true, 1.69f, 0.38f)
                lineTo(188.85f, 92f)
                arcTo(24f, 24f, 0f, false, false, 188f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcToRelative(32f, 32f, 0f, false, true, 0f, 64f)
                arcTo(4f, 4f, 0f, false, true, 186.31f, 99.62f)
                close()
                moveToRelative(-62.31f, 19f)
                lineToRelative(-24f, 12.8f)
                verticalLineToRelative(83.16f)
                arcToRelative(75.45f, 75.45f, 0f, false, false, 24f, 5.26f)
                close()
                moveTo(53.05f, 156.51f)
                arcToRelative(76.15f, 76.15f, 0f, false, false, 39f, 54.4f)
                verticalLineTo(135.73f)
                close()
                moveToRelative(54f, -93.86f)
                lineTo(67.15f, 44f)
                arcToRelative(24f, 24f, 0f, false, false, -4.6f, 47.36f)
                curveToRelative(1.1f, -1.37f, 2.22f, -2.71f, 3.41f, -4f)
                arcTo(83.89f, 83.89f, 0f, false, true, 107.08f, 62.65f)
                close()
            }
        }.build()
        return _NyTimesLogo!!
    }

@Suppress("ObjectPropertyName")
private var _NyTimesLogo: ImageVector? = null
