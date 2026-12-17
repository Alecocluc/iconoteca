package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Lighthouse: ImageVector
    get() {
        if (_Lighthouse != null) {
            return _Lighthouse!!
        }
        _Lighthouse = ImageVector.Builder(
            name = "Lighthouse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(181.61f, 112f)
                horizontalLineTo(74.39f)
                lineTo(80f, 56f)
                horizontalLineToRelative(96f)
                close()
                moveTo(192f, 215.24f)
                lineTo(187.23f, 168f)
                horizontalLineTo(68.77f)
                lineTo(64f, 215.24f)
                arcTo(8f, 8f, 0f, false, false, 72f, 224f)
                horizontalLineTo(184f)
                arcTo(8f, 8f, 0f, false, false, 192f, 215.24f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                horizontalLineTo(188.85f)
                lineTo(184f, 55.2f)
                arcTo(8f, 8f, 0f, false, false, 181.32f, 50f)
                lineTo(138.44f, 11.88f)
                lineToRelative(-0.2f, -0.17f)
                arcToRelative(16f, 16f, 0f, false, false, -20.48f, 0f)
                lineToRelative(-0.2f, 0.17f)
                lineTo(74.68f, 50f)
                arcTo(8f, 8f, 0f, false, false, 72f, 55.2f)
                lineTo(67.15f, 104f)
                horizontalLineTo(56f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(65.54f)
                lineToRelative(-9.47f, 94.48f)
                arcTo(16f, 16f, 0f, false, false, 72f, 232f)
                horizontalLineTo(184f)
                arcToRelative(16f, 16f, 0f, false, false, 15.92f, -17.56f)
                lineTo(190.46f, 120f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 208f, 80f)
                close()
                moveTo(128f, 24f)
                lineToRelative(27f, 24f)
                horizontalLineTo(101f)
                close()
                moveTo(87.24f, 64f)
                horizontalLineToRelative(81.52f)
                lineToRelative(4f, 40f)
                horizontalLineTo(136f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineTo(83.23f)
                close()
                moveTo(72f, 216f)
                lineToRelative(4f, -40f)
                horizontalLineTo(180f)
                lineToRelative(4f, 40f)
                close()
                moveToRelative(106.39f, -56f)
                horizontalLineTo(77.61f)
                lineToRelative(4f, -40f)
                horizontalLineToRelative(92.76f)
                close()
            }
        }.build()
        return _Lighthouse!!
    }

@Suppress("ObjectPropertyName")
private var _Lighthouse: ImageVector? = null
