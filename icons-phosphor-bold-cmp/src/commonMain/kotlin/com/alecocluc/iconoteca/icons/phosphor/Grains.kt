package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Grains: ImageVector
    get() {
        if (_Grains != null) {
            return _Grains!!
        }
        _Grains = ImageVector.Builder(
            name = "Grains",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 52f)
                arcToRelative(91.68f, 91.68f, 0f, false, false, -29.9f, 5f)
                curveToRelative(-15.39f, -28.76f, -43.4f, -43.06f, -44.73f, -43.72f)
                arcToRelative(12f, 12f, 0f, false, false, -10.74f, 0f)
                curveToRelative(-1.33f, 0.66f, -29.34f, 15f, -44.74f, 43.72f)
                arcTo(91.57f, 91.57f, 0f, false, false, 48f, 52f)
                arcTo(12f, 12f, 0f, false, false, 36f, 64f)
                verticalLineToRelative(80f)
                arcToRelative(92f, 92f, 0f, false, false, 184f, 0f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 208f, 52f)
                close()
                moveTo(60f, 77.06f)
                arcToRelative(68.15f, 68.15f, 0f, false, true, 55.72f, 60.73f)
                arcToRelative(91.89f, 91.89f, 0f, false, false, -55.72f, -29f)
                close()
                moveToRelative(56f, 133.88f)
                arcTo(68.12f, 68.12f, 0f, false, true, 60f, 144f)
                verticalLineTo(133.06f)
                arcTo(68.12f, 68.12f, 0f, false, true, 116f, 200f)
                close()
                moveTo(99.37f, 67.71f)
                curveToRelative(8.2f, -14.94f, 21.32f, -25f, 28.63f, -29.77f)
                curveToRelative(7.32f, 4.79f, 20.43f, 14.83f, 28.63f, 29.77f)
                arcTo(92.69f, 92.69f, 0f, false, false, 128f, 98.61f)
                arcTo(92.8f, 92.8f, 0f, false, false, 99.37f, 67.71f)
                close()
                moveTo(196f, 144f)
                arcToRelative(68.12f, 68.12f, 0f, false, true, -56f, 66.94f)
                verticalLineTo(200f)
                arcToRelative(68.12f, 68.12f, 0f, false, true, 56f, -66.94f)
                close()
                moveToRelative(0f, -35.22f)
                arcToRelative(91.89f, 91.89f, 0f, false, false, -55.72f, 29f)
                arcTo(68.15f, 68.15f, 0f, false, true, 196f, 77.06f)
                close()
            }
        }.build()
        return _Grains!!
    }

@Suppress("ObjectPropertyName")
private var _Grains: ImageVector? = null
