package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.LightningA: ImageVector
    get() {
        if (_LightningA != null) {
            return _LightningA!!
        }
        _LightningA = ImageVector.Builder(
            name = "LightningA",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(173.88f, 111.94f)
                arcToRelative(6f, 6f, 0f, false, false, -3.42f, -4.27f)
                lineTo(119f, 84.56f)
                lineTo(133f, 25.39f)
                arcToRelative(6f, 6f, 0f, false, false, -10.24f, -5.47f)
                lineTo(27.6f, 122.78f)
                arcToRelative(6f, 6f, 0f, false, false, 1.94f, 9.55f)
                lineTo(81f, 155.44f)
                lineTo(67f, 214.61f)
                arcToRelative(6f, 6f, 0f, false, false, 3f, 6.68f)
                arcToRelative(6f, 6f, 0f, false, false, 7.22f, -1.22f)
                lineToRelative(95.2f, -102.85f)
                arcTo(6f, 6f, 0f, false, false, 173.88f, 111.94f)
                close()
                moveToRelative(-90f, 83.21f)
                lineToRelative(9.92f, -41.76f)
                arcToRelative(6f, 6f, 0f, false, false, -3.38f, -6.86f)
                lineTo(42.08f, 124.8f)
                lineToRelative(74f, -80f)
                lineToRelative(-9.92f, 41.77f)
                arcToRelative(6f, 6f, 0f, false, false, 3.38f, 6.86f)
                lineToRelative(48.38f, 21.73f)
                close()
                moveToRelative(153.44f, 18.16f)
                lineToRelative(-36f, -72f)
                arcToRelative(6f, 6f, 0f, false, false, -10.74f, 0f)
                lineToRelative(-36f, 72f)
                arcToRelative(6f, 6f, 0f, false, false, 10.74f, 5.37f)
                lineTo(175.71f, 198f)
                horizontalLineToRelative(40.58f)
                lineToRelative(10.34f, 20.68f)
                arcTo(6f, 6f, 0f, false, false, 232f, 222f)
                arcToRelative(5.87f, 5.87f, 0f, false, false, 2.68f, -0.64f)
                arcTo(6f, 6f, 0f, false, false, 237.36f, 213.31f)
                close()
                moveTo(181.71f, 186f)
                lineTo(196f, 157.42f)
                lineTo(210.29f, 186f)
                close()
            }
        }.build()
        return _LightningA!!
    }

@Suppress("ObjectPropertyName")
private var _LightningA: ImageVector? = null
