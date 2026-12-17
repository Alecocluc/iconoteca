package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Tree: ImageVector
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
                moveTo(201.18f, 59.63f)
                arcToRelative(80f, 80f, 0f, false, false, -146.36f, 0f)
                arcTo(76.29f, 76.29f, 0f, false, false, 12f, 127.79f)
                curveToRelative(-0.11f, 41f, 33.1f, 75.15f, 74f, 76.19f)
                arcToRelative(75.84f, 75.84f, 0f, false, false, 30f, -5.31f)
                verticalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(198.67f)
                arcTo(75.79f, 75.79f, 0f, false, false, 168f, 204f)
                lineToRelative(2f, 0f)
                curveToRelative(40.94f, -1f, 74.15f, -35.22f, 74f, -76.19f)
                arcTo(76.29f, 76.29f, 0f, false, false, 201.18f, 59.63f)
                close()
                moveTo(169.35f, 180f)
                arcTo(51.51f, 51.51f, 0f, false, true, 140f, 171.8f)
                verticalLineTo(135.42f)
                lineToRelative(41.37f, -20.69f)
                arcToRelative(12f, 12f, 0f, true, false, -10.74f, -21.46f)
                lineTo(140f, 108.58f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(44.58f)
                lineTo(85.37f, 117.27f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 21.46f)
                lineTo(116f, 159.42f)
                verticalLineTo(171.8f)
                arcTo(51.43f, 51.43f, 0f, false, true, 86.65f, 180f)
                arcTo(52f, 52f, 0f, false, true, 66.27f, 80.76f)
                arcTo(20f, 20f, 0f, false, false, 76.34f, 70.34f)
                arcToRelative(56f, 56f, 0f, false, true, 103.32f, 0f)
                arcToRelative(20f, 20f, 0f, false, false, 10.07f, 10.42f)
                arcTo(52f, 52f, 0f, false, true, 169.35f, 180f)
                close()
            }
        }.build()
        return _Tree!!
    }

@Suppress("ObjectPropertyName")
private var _Tree: ImageVector? = null
