package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.DropHalf: ImageVector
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
                moveTo(172.53f, 49.06f)
                arcToRelative(251.42f, 251.42f, 0f, false, false, -41.09f, -38f)
                arcToRelative(6f, 6f, 0f, false, false, -6.88f, 0f)
                arcToRelative(251.42f, 251.42f, 0f, false, false, -41.09f, 38f)
                curveTo(56.34f, 80.26f, 42f, 113.09f, 42f, 144f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                curveTo(214f, 113.09f, 199.66f, 80.26f, 172.53f, 49.06f)
                close()
                moveTo(202f, 144f)
                arcToRelative(75f, 75f, 0f, false, true, -0.69f, 10f)
                horizontalLineTo(134f)
                verticalLineTo(134f)
                horizontalLineToRelative(67.44f)
                arcTo(92.09f, 92.09f, 0f, false, true, 202f, 144f)
                close()
                moveTo(186.8f, 90f)
                horizontalLineTo(134f)
                verticalLineTo(70f)
                horizontalLineToRelative(39.89f)
                arcTo(176f, 176f, 0f, false, true, 186.8f, 90f)
                close()
                moveTo(134f, 198f)
                horizontalLineToRelative(44.52f)
                arcTo(73.76f, 73.76f, 0f, false, true, 134f, 217.74f)
                close()
                moveToRelative(0f, -12f)
                verticalLineTo(166f)
                horizontalLineToRelative(64.66f)
                arcToRelative(74.05f, 74.05f, 0f, false, true, -9.78f, 20f)
                close()
                moveToRelative(0f, -64f)
                verticalLineTo(102f)
                horizontalLineToRelative(58.7f)
                arcToRelative(117.43f, 117.43f, 0f, false, true, 6.69f, 20f)
                close()
                moveToRelative(30.29f, -64f)
                horizontalLineTo(134f)
                verticalLineTo(28.3f)
                arcTo(257.09f, 257.09f, 0f, false, true, 164.29f, 58f)
                close()
                moveTo(54f, 144f)
                curveToRelative(0f, -53.42f, 47.35f, -98.56f, 68f, -115.7f)
                verticalLineTo(217.74f)
                arcTo(74.09f, 74.09f, 0f, false, true, 54f, 144f)
                close()
            }
        }.build()
        return _DropHalf!!
    }

@Suppress("ObjectPropertyName")
private var _DropHalf: ImageVector? = null
