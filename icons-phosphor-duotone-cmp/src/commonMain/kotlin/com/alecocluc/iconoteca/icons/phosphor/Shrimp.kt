package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Shrimp: ImageVector
    get() {
        if (_Shrimp != null) {
            return _Shrimp!!
        }
        _Shrimp = ImageVector.Builder(
            name = "Shrimp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(112f, 80f)
                horizontalLineToRelative(0f)
                verticalLineToRelative(72f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                verticalLineToRelative(32f)
                horizontalLineTo(96f)
                arcTo(72f, 72f, 0f, false, true, 96f, 80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(136f, 116f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 136f, 116f)
                close()
                moveToRelative(87.8f, -30.62f)
                arcTo(80.09f, 80.09f, 0f, false, true, 144f, 160f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(120f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(96f)
                arcTo(80f, 80f, 0f, false, true, 96f, 72f)
                horizontalLineTo(212f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(128f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(84f)
                arcToRelative(28f, 28f, 0f, false, true, 11.8f, 53.38f)
                close()
                moveToRelative(-173f, 111.91f)
                lineToRelative(33.22f, -23.73f)
                curveToRelative(0f, -0.51f, 0f, -1f, 0f, -1.56f)
                arcToRelative(28f, 28f, 0f, false, true, 1f, -7.48f)
                lineTo(33f, 140.87f)
                arcToRelative(63.74f, 63.74f, 0f, false, false, 17.84f, 56.42f)
                close()
                moveToRelative(39f, -8.2f)
                lineTo(64.12f, 207.46f)
                arcTo(63.6f, 63.6f, 0f, false, false, 96f, 216f)
                horizontalLineToRelative(8f)
                verticalLineTo(198.83f)
                arcTo(28.13f, 28.13f, 0f, false, true, 89.84f, 189.09f)
                close()
                moveTo(104f, 145.17f)
                verticalLineTo(88f)
                horizontalLineTo(96f)
                arcToRelative(64.07f, 64.07f, 0f, false, false, -58.22f, 37.48f)
                lineToRelative(55.87f, 25.39f)
                arcTo(28f, 28f, 0f, false, true, 104f, 145.17f)
                close()
                moveTo(207.5f, 88f)
                horizontalLineTo(120f)
                verticalLineToRelative(56f)
                horizontalLineToRelative(24f)
                arcTo(64.09f, 64.09f, 0f, false, false, 207.5f, 88f)
                close()
            }
        }.build()
        return _Shrimp!!
    }

@Suppress("ObjectPropertyName")
private var _Shrimp: ImageVector? = null
