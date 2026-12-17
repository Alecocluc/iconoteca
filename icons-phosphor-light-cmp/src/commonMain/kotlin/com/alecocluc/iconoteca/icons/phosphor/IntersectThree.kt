package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.IntersectThree: ImageVector
    get() {
        if (_IntersectThree != null) {
            return _IntersectThree!!
        }
        _IntersectThree = ImageVector.Builder(
            name = "IntersectThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(193.78f, 97.13f)
                curveToRelative(0.13f, -1.69f, 0.22f, -3.4f, 0.22f, -5.13f)
                arcTo(66f, 66f, 0f, false, false, 62f, 92f)
                curveToRelative(0f, 1.73f, 0.09f, 3.44f, 0.22f, 5.13f)
                arcTo(66f, 66f, 0f, true, false, 128f, 211.27f)
                arcTo(66f, 66f, 0f, true, false, 193.78f, 97.13f)
                close()
                moveTo(74f, 92f)
                arcToRelative(54f, 54f, 0f, false, true, 108f, 0f)
                curveToRelative(0f, 0.17f, 0f, 0.34f, 0f, 0.51f)
                arcToRelative(65.75f, 65.75f, 0f, false, false, -54f, 8.22f)
                arcToRelative(65.75f, 65.75f, 0f, false, false, -54f, -8.22f)
                curveTo(74f, 92.34f, 74f, 92.17f, 74f, 92f)
                close()
                moveToRelative(72f, 64f)
                arcToRelative(53.88f, 53.88f, 0f, false, true, -18f, 40.21f)
                arcTo(53.88f, 53.88f, 0f, false, true, 110f, 156f)
                curveToRelative(0f, -0.17f, 0f, -0.34f, 0f, -0.51f)
                arcToRelative(65.73f, 65.73f, 0f, false, false, 36f, 0f)
                curveTo(146f, 155.66f, 146f, 155.83f, 146f, 156f)
                close()
                moveToRelative(-18f, -10f)
                arcToRelative(53.61f, 53.61f, 0f, false, true, -16.5f, -2.59f)
                arcTo(54.09f, 54.09f, 0f, false, true, 128f, 115.79f)
                arcToRelative(54.09f, 54.09f, 0f, false, true, 16.5f, 27.62f)
                arcTo(53.61f, 53.61f, 0f, false, true, 128f, 146f)
                close()
                moveToRelative(-27.6f, -7.61f)
                arcToRelative(54.14f, 54.14f, 0f, false, true, -24.9f, -33.8f)
                arcTo(53.85f, 53.85f, 0f, false, true, 118f, 108.71f)
                arcTo(66.09f, 66.09f, 0f, false, false, 100.4f, 138.39f)
                close()
                moveTo(138f, 108.71f)
                arcToRelative(53.85f, 53.85f, 0f, false, true, 42.53f, -4.12f)
                arcToRelative(54.14f, 54.14f, 0f, false, true, -24.9f, 33.8f)
                arcTo(66.09f, 66.09f, 0f, false, false, 138f, 108.71f)
                close()
                moveTo(92f, 210f)
                arcTo(54f, 54f, 0f, false, true, 64.4f, 109.61f)
                arcToRelative(66.29f, 66.29f, 0f, false, false, 33.82f, 41.26f)
                curveToRelative(-0.13f, 1.69f, -0.22f, 3.4f, -0.22f, 5.13f)
                arcToRelative(65.8f, 65.8f, 0f, false, false, 20f, 47.29f)
                arcTo(53.64f, 53.64f, 0f, false, true, 92f, 210f)
                close()
                moveToRelative(72f, 0f)
                arcToRelative(53.64f, 53.64f, 0f, false, true, -26f, -6.71f)
                arcTo(65.8f, 65.8f, 0f, false, false, 158f, 156f)
                curveToRelative(0f, -1.73f, -0.09f, -3.44f, -0.22f, -5.13f)
                arcToRelative(66.29f, 66.29f, 0f, false, false, 33.82f, -41.26f)
                arcTo(54f, 54f, 0f, false, true, 164f, 210f)
                close()
            }
        }.build()
        return _IntersectThree!!
    }

@Suppress("ObjectPropertyName")
private var _IntersectThree: ImageVector? = null
