package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DropHalf: ImageVector
    get() {
        if (_DropHalf != null) {
            return _DropHalf!!
        }
        _DropHalf = ImageVector.Builder(
            name = "DropHalf",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(134.88f, 6.17f)
                arcToRelative(12f, 12f, 0f, false, false, -13.76f, 0f)
                arcToRelative(259f, 259f, 0f, false, false, -42.18f, 39f)
                curveTo(50.85f, 77.43f, 36f, 111.63f, 36f, 144f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                curveTo(220f, 66.64f, 138.36f, 8.6f, 134.88f, 6.17f)
                close()
                moveTo(194.08f, 160f)
                horizontalLineTo(140f)
                verticalLineTo(144f)
                horizontalLineToRelative(56f)
                arcTo(68f, 68f, 0f, false, true, 194.08f, 160f)
                close()
                moveTo(140f, 120f)
                verticalLineTo(104f)
                horizontalLineToRelative(47f)
                arcToRelative(115f, 115f, 0f, false, true, 5.68f, 16f)
                close()
                moveToRelative(19.3f, -58.71f)
                arcTo(197.29f, 197.29f, 0f, false, true, 173.68f, 80f)
                horizontalLineTo(140f)
                verticalLineTo(41.46f)
                arcTo(243.5f, 243.5f, 0f, false, true, 159.3f, 61.29f)
                close()
                moveTo(60f, 144f)
                curveToRelative(0f, -33.31f, 20f, -63.37f, 36.7f, -82.71f)
                arcTo(243.5f, 243.5f, 0f, false, true, 116f, 41.46f)
                verticalLineTo(210.92f)
                arcTo(68.1f, 68.1f, 0f, false, true, 60f, 144f)
                close()
                moveToRelative(80f, 66.92f)
                verticalLineTo(184f)
                horizontalLineToRelative(42.94f)
                arcTo(68f, 68f, 0f, false, true, 140f, 210.92f)
                close()
            }
        }.build()
        return _DropHalf!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalf: ImageVector? = null
