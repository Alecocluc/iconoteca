package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Tree: ImageVector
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
                moveTo(197.26f, 64.41f)
                arcToRelative(2f, 2f, 0f, false, true, -1f, -1f)
                arcToRelative(74f, 74f, 0f, false, false, -136.52f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -1f, 1f)
                arcTo(70.25f, 70.25f, 0f, false, false, 18f, 127.8f)
                curveTo(17.9f, 165.54f, 48.49f, 197f, 86.2f, 198f)
                arcToRelative(69.4f, 69.4f, 0f, false, false, 35.8f, -8.8f)
                verticalLineTo(232f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(189.18f)
                arcTo(69.54f, 69.54f, 0f, false, false, 168f, 198f)
                lineToRelative(1.81f, 0f)
                curveToRelative(37.7f, -1f, 68.29f, -32.44f, 68.19f, -70.18f)
                arcTo(70.27f, 70.27f, 0f, false, false, 197.26f, 64.41f)
                close()
                moveTo(169.5f, 186f)
                arcToRelative(57.58f, 57.58f, 0f, false, true, -33.69f, -9.74f)
                arcToRelative(14.77f, 14.77f, 0f, false, false, -1.81f, -1f)
                verticalLineToRelative(-43.5f)
                lineToRelative(44.68f, -22.34f)
                arcToRelative(6f, 6f, 0f, true, false, -5.36f, -10.74f)
                lineTo(134f, 118.29f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(54.29f)
                lineTo(82.68f, 122.63f)
                arcToRelative(6f, 6f, 0f, false, false, -5.36f, 10.74f)
                lineTo(122f, 155.71f)
                verticalLineToRelative(19.5f)
                arcToRelative(14.77f, 14.77f, 0f, false, false, -1.81f, 1f)
                arcTo(57.51f, 57.51f, 0f, false, true, 86.5f, 186f)
                arcTo(58f, 58f, 0f, false, true, 63.76f, 75.31f)
                arcTo(14f, 14f, 0f, false, false, 70.81f, 68f)
                arcToRelative(62f, 62f, 0f, false, true, 114.38f, 0f)
                arcToRelative(14f, 14f, 0f, false, false, 7.05f, 7.29f)
                arcTo(58f, 58f, 0f, false, true, 169.5f, 186f)
                close()
            }
        }.build()
        return _Tree!!
    }

@Suppress("ObjectPropertyName")
private var _Tree: ImageVector? = null
