package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.DribbbleLogo: ImageVector
    get() {
        if (_DribbbleLogo != null) {
            return _DribbbleLogo!!
        }
        _DribbbleLogo = ImageVector.Builder(
            name = "DribbbleLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 20f)
                arcTo(108f, 108f, 0f, true, false, 236f, 128f)
                arcTo(108.12f, 108.12f, 0f, false, false, 128f, 20f)
                close()
                moveToRelative(83.13f, 96f)
                curveToRelative(-1f, 0f, -2.08f, 0f, -3.12f, 0f)
                arcToRelative(172.63f, 172.63f, 0f, false, false, -41.39f, 5.06f)
                arcTo(171.26f, 171.26f, 0f, false, false, 156f, 97.39f)
                arcTo(172.34f, 172.34f, 0f, false, false, 188.9f, 70.24f)
                arcTo(83.72f, 83.72f, 0f, false, true, 211.13f, 116f)
                close()
                moveTo(170f, 55.3f)
                arcToRelative(148.53f, 148.53f, 0f, false, true, -27f, 21.88f)
                arcToRelative(173.29f, 173.29f, 0f, false, false, -30.58f, -31.71f)
                arcTo(83.52f, 83.52f, 0f, false, true, 170f, 55.3f)
                close()
                moveToRelative(-84.46f, 0.27f)
                arcToRelative(149.23f, 149.23f, 0f, false, true, 35.9f, 32.87f)
                arcTo(147.73f, 147.73f, 0f, false, true, 64f, 100f)
                curveToRelative(-5f, 0f, -10f, -0.26f, -14.94f, -0.75f)
                arcTo(84.49f, 84.49f, 0f, false, true, 85.53f, 55.57f)
                close()
                moveTo(44f, 128f)
                curveToRelative(0f, -1.73f, 0.07f, -3.44f, 0.17f, -5.14f)
                arcTo(175.15f, 175.15f, 0f, false, false, 64f, 124f)
                arcToRelative(171.8f, 171.8f, 0f, false, false, 70.84f, -15.22f)
                arcToRelative(145.82f, 145.82f, 0f, false, true, 8.92f, 19.65f)
                arcToRelative(170.71f, 170.71f, 0f, false, false, -21.52f, 10.44f)
                arcToRelative(173f, 173f, 0f, false, false, -53.68f, 48.44f)
                arcTo(83.77f, 83.77f, 0f, false, true, 44f, 128f)
                close()
                moveToRelative(43.77f, 73.72f)
                arcToRelative(149f, 149f, 0f, false, true, 46.46f, -42.06f)
                arcToRelative(147.2f, 147.2f, 0f, false, true, 16f, -7.94f)
                arcToRelative(148.52f, 148.52f, 0f, false, true, 2.67f, 28f)
                arcTo(148.66f, 148.66f, 0f, false, true, 150f, 209.06f)
                arcToRelative(83.81f, 83.81f, 0f, false, true, -62.22f, -7.34f)
                close()
                moveToRelative(88.29f, -4.89f)
                curveToRelative(0.56f, -5.68f, 0.86f, -11.4f, 0.86f, -17.14f)
                arcToRelative(172.57f, 172.57f, 0f, false, false, -3.72f, -35.54f)
                arcTo(148.85f, 148.85f, 0f, false, true, 208f, 140f)
                curveToRelative(1f, 0f, 2.07f, 0f, 3.11f, 0f)
                arcTo(84.07f, 84.07f, 0f, false, true, 176.06f, 196.83f)
                close()
            }
        }.build()
        return _DribbbleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DribbbleLogo: ImageVector? = null
