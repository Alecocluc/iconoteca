package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Tree: ImageVector
    get() {
        if (_Tree != null) {
            return _Tree!!
        }
        _Tree = ImageVector.Builder(
            name = "Tree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 127.82f)
                arcToRelative(64f, 64f, 0f, false, true, -99.52f, 53.41f)
                arcToRelative(8f, 8f, 0f, false, false, -9f, 0f)
                arcTo(64f, 64f, 0f, true, true, 61.25f, 69.86f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, -4.17f)
                arcToRelative(68f, 68f, 0f, false, true, 125.44f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, 4.17f)
                arcTo(64f, 64f, 0f, false, true, 232f, 127.82f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.1f, 62.6f)
                arcToRelative(76f, 76f, 0f, false, false, -140.2f, 0f)
                arcTo(72.29f, 72.29f, 0f, false, false, 16f, 127.8f)
                curveTo(15.89f, 166.62f, 47.36f, 199f, 86.14f, 200f)
                arcTo(71.68f, 71.68f, 0f, false, false, 120f, 192.49f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(192.49f)
                arcTo(71.45f, 71.45f, 0f, false, false, 168f, 200f)
                lineToRelative(1.86f, 0f)
                curveToRelative(38.78f, -1f, 70.25f, -33.36f, 70.14f, -72.18f)
                arcTo(72.26f, 72.26f, 0f, false, false, 198.1f, 62.6f)
                close()
                moveTo(169.45f, 184f)
                arcToRelative(55.7f, 55.7f, 0f, false, true, -32.52f, -9.4f)
                quadToRelative(-0.47f, -0.3f, -0.93f, -0.57f)
                verticalLineTo(132.94f)
                lineToRelative(43.58f, -21.78f)
                arcToRelative(8f, 8f, 0f, true, false, -7.16f, -14.32f)
                lineTo(136f, 115.06f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(51.06f)
                lineTo(83.58f, 120.84f)
                arcToRelative(8f, 8f, 0f, true, false, -7.16f, 14.32f)
                lineTo(120f, 156.94f)
                verticalLineTo(174f)
                curveToRelative(-0.31f, 0.18f, -0.62f, 0.37f, -0.92f, 0.57f)
                arcTo(55.73f, 55.73f, 0f, false, true, 86.55f, 184f)
                arcToRelative(56f, 56f, 0f, false, true, -22f, -106.86f)
                arcToRelative(15.9f, 15.9f, 0f, false, false, 8.05f, -8.33f)
                arcToRelative(60f, 60f, 0f, false, true, 110.7f, 0f)
                arcToRelative(15.9f, 15.9f, 0f, false, false, 8.05f, 8.33f)
                arcToRelative(56f, 56f, 0f, false, true, -22f, 106.86f)
                close()
            }
        }.build()
        return _Tree!!
    }

@Suppress("ObjectPropertyName")
private var _Tree: ImageVector? = null
