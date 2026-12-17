package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Certificate: ImageVector
    get() {
        if (_Certificate != null) {
            return _Certificate!!
        }
        _Certificate = ImageVector.Builder(
            name = "Certificate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 56f)
                verticalLineTo(92.23f)
                arcToRelative(48f, 48f, 0f, true, false, -64f, 71.57f)
                horizontalLineToRelative(0f)
                verticalLineTo(192f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 128f)
                arcToRelative(56f, 56f, 0f, true, false, -96f, 39.14f)
                verticalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 11.58f, 7.16f)
                lineTo(192f, 216.94f)
                lineToRelative(28.42f, 14.22f)
                arcTo(8f, 8f, 0f, false, false, 232f, 224f)
                verticalLineTo(167.14f)
                arcTo(55.81f, 55.81f, 0f, false, false, 248f, 128f)
                close()
                moveTo(192f, 88f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, 40f)
                arcTo(40f, 40f, 0f, false, true, 192f, 88f)
                close()
                moveToRelative(3.58f, 112.84f)
                arcToRelative(8f, 8f, 0f, false, false, -7.16f, 0f)
                lineTo(168f, 211.06f)
                verticalLineTo(178.59f)
                arcToRelative(55.94f, 55.94f, 0f, false, false, 48f, 0f)
                verticalLineToRelative(32.47f)
                close()
                moveTo(136f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                horizontalLineTo(40f)
                verticalLineTo(184f)
                horizontalLineToRelative(88f)
                arcTo(8f, 8f, 0f, false, true, 136f, 192f)
                close()
                moveToRelative(-16f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 120f, 136f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 120f, 104f)
                close()
            }
        }.build()
        return _Certificate!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate: ImageVector? = null
