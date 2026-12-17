package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.LinkBreak: ImageVector
    get() {
        if (_LinkBreak != null) {
            return _LinkBreak!!
        }
        _LinkBreak = ImageVector.Builder(
            name = "LinkBreak",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(196.28f, 116.28f)
                lineToRelative(-80f, 80f)
                arcToRelative(40f, 40f, 0f, false, true, -56.56f, -56.56f)
                lineToRelative(80f, -80f)
                arcToRelative(40f, 40f, 0f, false, true, 56.56f, 56.56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190.63f, 65.37f)
                arcToRelative(32f, 32f, 0f, false, false, -45.19f, -0.06f)
                lineTo(133.79f, 77.52f)
                arcToRelative(8f, 8f, 0f, false, true, -11.58f, -11f)
                lineToRelative(11.72f, -12.29f)
                arcToRelative(1.59f, 1.59f, 0f, false, true, 0.13f, -0.13f)
                arcToRelative(48f, 48f, 0f, false, true, 67.88f, 67.88f)
                arcToRelative(1.59f, 1.59f, 0f, false, true, -0.13f, 0.13f)
                lineToRelative(-12.29f, 11.72f)
                arcToRelative(8f, 8f, 0f, false, true, -11f, -11.58f)
                lineToRelative(12.21f, -11.65f)
                arcTo(32f, 32f, 0f, false, false, 190.63f, 65.37f)
                close()
                moveTo(122.21f, 178.48f)
                lineToRelative(-11.65f, 12.21f)
                arcToRelative(32f, 32f, 0f, false, true, -45.25f, -45.25f)
                lineToRelative(12.21f, -11.65f)
                arcToRelative(8f, 8f, 0f, false, false, -11f, -11.58f)
                lineTo(54.19f, 133.93f)
                arcToRelative(1.59f, 1.59f, 0f, false, false, -0.13f, 0.13f)
                arcToRelative(48f, 48f, 0f, false, false, 67.88f, 67.88f)
                arcToRelative(1.59f, 1.59f, 0f, false, false, 0.13f, -0.13f)
                lineToRelative(11.72f, -12.29f)
                arcToRelative(8f, 8f, 0f, true, false, -11.58f, -11f)
                close()
                moveTo(208f, 152f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(48f, 104f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(112f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(184f)
                arcTo(8f, 8f, 0f, false, false, 160f, 176f)
                close()
                moveTo(96f, 80f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, false, 96f, 80f)
                close()
            }
        }.build()
        return _LinkBreak!!
    }

@Suppress("ObjectPropertyName")
private var _LinkBreak: ImageVector? = null
