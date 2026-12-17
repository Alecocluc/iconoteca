package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DiamondsFour: ImageVector
    get() {
        if (_DiamondsFour != null) {
            return _DiamondsFour!!
        }
        _DiamondsFour = ImageVector.Builder(
            name = "DiamondsFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(114f, 102.18f)
                arcToRelative(19.87f, 19.87f, 0f, false, false, 28.08f, 0f)
                lineTo(170.19f, 74f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 0f, -28.07f)
                lineTo(142f, 17.8f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, -28.08f, 0f)
                lineTo(85.81f, 46f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 0f, 28.07f)
                close()
                moveToRelative(14f, -64.47f)
                lineTo(150.28f, 60f)
                lineTo(128f, 82.28f)
                lineTo(105.72f, 60f)
                close()
                moveTo(238.19f, 114f)
                lineTo(210f, 85.81f)
                arcToRelative(19.88f, 19.88f, 0f, false, false, -28.08f, 0f)
                lineTo(153.81f, 114f)
                arcToRelative(19.87f, 19.87f, 0f, false, false, 0f, 28.08f)
                lineTo(182f, 170.19f)
                horizontalLineToRelative(0f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 28.08f, 0f)
                lineTo(238.19f, 142f)
                arcToRelative(19.87f, 19.87f, 0f, false, false, 0f, -28.08f)
                close()
                moveTo(196f, 150.28f)
                lineTo(173.72f, 128f)
                lineTo(196f, 105.72f)
                lineTo(218.28f, 128f)
                close()
                moveTo(108f, 128f)
                arcToRelative(19.73f, 19.73f, 0f, false, false, -5.81f, -14f)
                lineTo(74f, 85.81f)
                arcToRelative(19.88f, 19.88f, 0f, false, false, -28.08f, 0f)
                lineTo(17.81f, 114f)
                arcToRelative(19.87f, 19.87f, 0f, false, false, 0f, 28.08f)
                lineTo(46f, 170.19f)
                horizontalLineToRelative(0f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 28.08f, 0f)
                lineTo(102.19f, 142f)
                arcTo(19.73f, 19.73f, 0f, false, false, 108f, 128f)
                close()
                moveTo(60f, 150.28f)
                lineTo(37.72f, 128f)
                lineTo(60f, 105.72f)
                lineTo(82.28f, 128f)
                close()
                moveToRelative(82f, 3.53f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, -28.08f, 0f)
                lineTo(85.81f, 182f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 0f, 28.07f)
                lineTo(114f, 238.2f)
                horizontalLineToRelative(0f)
                arcToRelative(19.89f, 19.89f, 0f, false, false, 28.08f, 0f)
                lineTo(170.19f, 210f)
                arcToRelative(19.86f, 19.86f, 0f, false, false, 0f, -28.07f)
                close()
                moveToRelative(-14f, 64.48f)
                lineTo(105.72f, 196f)
                lineTo(128f, 173.72f)
                lineTo(150.28f, 196f)
                close()
            }
        }.build()
        return _DiamondsFour!!
    }

@Suppress("ObjectPropertyName")
private var _DiamondsFour: ImageVector? = null
