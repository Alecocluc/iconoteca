package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Tree: ImageVector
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
            ) {
                moveTo(128f, 187.88f)
                reflectiveCurveToRelative(0f, 0f, -0.06f, 0f)
                arcToRelative(71.3f, 71.3f, 0f, false, true, -8f, 4.61f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(192.49f)
                arcToRelative(71.3f, 71.3f, 0f, false, true, -8f, -4.61f)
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
                verticalLineTo(156.94f)
                lineTo(76.42f, 135.16f)
                arcToRelative(8f, 8f, 0f, true, true, 7.16f, -14.32f)
                lineTo(120f, 139.06f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(27.06f)
                lineToRelative(36.42f, -18.22f)
                arcToRelative(8f, 8f, 0f, true, true, 7.16f, 14.32f)
                lineTo(136f, 132.94f)
                verticalLineToRelative(59.55f)
                arcTo(71.45f, 71.45f, 0f, false, false, 168f, 200f)
                lineToRelative(1.86f, 0f)
                curveToRelative(38.78f, -1f, 70.25f, -33.36f, 70.14f, -72.18f)
                arcTo(72.26f, 72.26f, 0f, false, false, 198.1f, 62.6f)
                close()
            }
        }.build()
        return _Tree!!
    }

@Suppress("ObjectPropertyName")
private var _Tree: ImageVector? = null
