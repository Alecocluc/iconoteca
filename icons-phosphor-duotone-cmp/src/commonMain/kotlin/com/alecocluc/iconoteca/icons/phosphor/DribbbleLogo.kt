package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.DribbbleLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(87.65f, 96.18f)
                quadTo(211.83f, 120f, 208f, 120f)
                arcToRelative(168.58f, 168.58f, 0f, false, false, -43.94f, 5.84f)
                arcTo(166.52f, 166.52f, 0f, false, false, 150.61f, 96f)
                arcToRelative(168.32f, 168.32f, 0f, false, false, 38.2f, -31.55f)
                arcTo(87.78f, 87.78f, 0f, false, true, 215.65f, 120.18f)
                close()
                moveTo(176.28f, 54.46f)
                arcTo(151.75f, 151.75f, 0f, false, true, 142f, 82.52f)
                arcToRelative(169.22f, 169.22f, 0f, false, false, -38.63f, -39f)
                arcToRelative(88f, 88f, 0f, false, true, 73f, 10.94f)
                close()
                moveTo(85.65f, 50.88f)
                arcToRelative(153.13f, 153.13f, 0f, false, true, 42f, 39.18f)
                arcTo(151.82f, 151.82f, 0f, false, true, 64f, 104f)
                arcToRelative(154.19f, 154.19f, 0f, false, true, -20.28f, -1.35f)
                arcTo(88.39f, 88.39f, 0f, false, true, 85.65f, 50.88f)
                close()
                moveTo(40f, 128f)
                arcToRelative(87.73f, 87.73f, 0f, false, true, 0.53f, -9.64f)
                arcTo(168.85f, 168.85f, 0f, false, false, 64f, 120f)
                arcToRelative(167.84f, 167.84f, 0f, false, false, 72.52f, -16.4f)
                arcToRelative(150.82f, 150.82f, 0f, false, true, 12.31f, 27.13f)
                arcToRelative(167.11f, 167.11f, 0f, false, false, -24.59f, 11.6f)
                arcToRelative(169.22f, 169.22f, 0f, false, false, -55.07f, 51.06f)
                arcTo(87.8f, 87.8f, 0f, false, true, 40f, 128f)
                close()
                moveToRelative(42f, 75f)
                arcToRelative(152.91f, 152.91f, 0f, false, true, 50.24f, -46.79f)
                arcToRelative(148.81f, 148.81f, 0f, false, true, 20.95f, -10f)
                arcToRelative(152.48f, 152.48f, 0f, false, true, 3.73f, 33.47f)
                arcToRelative(152.93f, 152.93f, 0f, false, true, -3.49f, 32.56f)
                arcTo(87.92f, 87.92f, 0f, false, true, 82f, 203f)
                close()
                moveToRelative(89.06f, 1.73f)
                arcToRelative(170f, 170f, 0f, false, false, 1.86f, -25f)
                arcToRelative(168.69f, 168.69f, 0f, false, false, -4.45f, -38.47f)
                arcTo(152.31f, 152.31f, 0f, false, true, 208f, 136f)
                quadToRelative(3.8f, 0f, 7.61f, 0.19f)
                arcTo(88.13f, 88.13f, 0f, false, true, 171.06f, 204.72f)
                close()
            }
        }.build()
        return _DribbbleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _DribbbleLogo: ImageVector? = null
