package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BowlFood: ImageVector
    get() {
        if (_BowlFood != null) {
            return _BowlFood!!
        }
        _BowlFood = ImageVector.Builder(
            name = "BowlFood",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 100f)
                horizontalLineToRelative(-4.78f)
                arcToRelative(92f, 92f, 0f, false, false, -182.44f, 0f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                arcToRelative(108.38f, 108.38f, 0f, false, false, 56f, 94.68f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineToRelative(-1.32f)
                arcTo(108.38f, 108.38f, 0f, false, false, 236f, 112f)
                arcTo(12f, 12f, 0f, false, false, 224f, 100f)
                close()
                moveTo(170.29f, 60.06f)
                arcTo(92f, 92f, 0f, false, false, 127.19f, 100f)
                horizontalLineTo(106f)
                arcToRelative(68.27f, 68.27f, 0f, false, true, 62f, -40f)
                curveTo(168.76f, 60f, 169.52f, 60f, 170.29f, 60.06f)
                close()
                moveToRelative(17.22f, 19.08f)
                arcTo(67.66f, 67.66f, 0f, false, true, 194.92f, 100f)
                horizontalLineTo(156.13f)
                arcTo(67.91f, 67.91f, 0f, false, true, 187.51f, 79.14f)
                close()
                moveTo(128f, 44f)
                curveToRelative(0.83f, 0f, 1.65f, 0f, 2.48f, 0.06f)
                arcTo(92.3f, 92.3f, 0f, false, false, 80.37f, 100f)
                horizontalLineTo(61.08f)
                arcTo(68.1f, 68.1f, 0f, false, true, 128f, 44f)
                close()
                moveToRelative(35f, 144.39f)
                arcToRelative(12f, 12f, 0f, false, false, -7f, 10.91f)
                verticalLineTo(204f)
                horizontalLineTo(100f)
                verticalLineToRelative(-4.7f)
                arcToRelative(12f, 12f, 0f, false, false, -7f, -10.91f)
                arcTo(84.32f, 84.32f, 0f, false, true, 44.87f, 124f)
                horizontalLineTo(211.13f)
                arcTo(84.32f, 84.32f, 0f, false, true, 163f, 188.39f)
                close()
            }
        }.build()
        return _BowlFood!!
    }

@Suppress("ObjectPropertyName")
private var _BowlFood: ImageVector? = null
