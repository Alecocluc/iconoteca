package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UserCircleGear: ImageVector
    get() {
        if (_UserCircleGear != null) {
            return _UserCircleGear!!
        }
        _UserCircleGear = ImageVector.Builder(
            name = "UserCircleGear",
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
                arcToRelative(95.76f, 95.76f, 0f, false, true, -31.8f, 71.37f)
                arcTo(72f, 72f, 0f, false, false, 128f, 160f)
                arcToRelative(40f, 40f, 0f, true, false, -40f, -40f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                arcToRelative(72f, 72f, 0f, false, false, -64.2f, 39.37f)
                horizontalLineToRelative(0f)
                arcTo(96f, 96f, 0f, false, true, 184.92f, 50.69f)
                arcToRelative(16f, 16f, 0f, false, false, 20.39f, 20.39f)
                arcTo(95.61f, 95.61f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228.25f, 63.07f)
                lineToRelative(-4.66f, -2.69f)
                arcToRelative(23.6f, 23.6f, 0f, false, false, 0f, -8.76f)
                lineToRelative(4.66f, -2.69f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -13.86f)
                lineToRelative(-4.67f, 2.7f)
                arcTo(23.92f, 23.92f, 0f, false, false, 208f, 33.38f)
                verticalLineTo(28f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(5.38f)
                arcToRelative(23.92f, 23.92f, 0f, false, false, -7.58f, 4.39f)
                lineToRelative(-4.67f, -2.7f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, 13.86f)
                lineToRelative(4.66f, 2.69f)
                arcToRelative(23.6f, 23.6f, 0f, false, false, 0f, 8.76f)
                lineToRelative(-4.66f, 2.69f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, 14.93f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, 4f, -1.07f)
                lineToRelative(4.67f, -2.7f)
                arcTo(23.92f, 23.92f, 0f, false, false, 192f, 78.62f)
                verticalLineTo(84f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(78.62f)
                arcToRelative(23.92f, 23.92f, 0f, false, false, 7.58f, -4.39f)
                lineToRelative(4.67f, 2.7f)
                arcToRelative(7.92f, 7.92f, 0f, false, false, 4f, 1.07f)
                arcToRelative(8f, 8f, 0f, false, false, 4f, -14.93f)
                close()
                moveTo(192f, 56f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 192f, 56f)
                close()
                moveToRelative(29.35f, 48.11f)
                arcToRelative(8f, 8f, 0f, false, false, -6.57f, 9.21f)
                arcTo(88.85f, 88.85f, 0f, false, true, 216f, 128f)
                arcToRelative(87.62f, 87.62f, 0f, false, true, -22.24f, 58.41f)
                arcToRelative(79.66f, 79.66f, 0f, false, false, -36.06f, -28.75f)
                arcToRelative(48f, 48f, 0f, true, false, -59.4f, 0f)
                arcToRelative(79.66f, 79.66f, 0f, false, false, -36.06f, 28.75f)
                arcTo(88f, 88f, 0f, false, true, 128f, 40f)
                arcToRelative(88.76f, 88.76f, 0f, false, true, 14.68f, 1.22f)
                arcToRelative(8f, 8f, 0f, false, false, 2.64f, -15.78f)
                arcToRelative(103.92f, 103.92f, 0f, true, false, 85.24f, 85.24f)
                arcTo(8f, 8f, 0f, false, false, 221.35f, 104.11f)
                close()
                moveTo(96f, 120f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, 32f)
                arcTo(32f, 32f, 0f, false, true, 96f, 120f)
                close()
                moveTo(74.08f, 197.5f)
                arcToRelative(64f, 64f, 0f, false, true, 107.84f, 0f)
                arcToRelative(87.83f, 87.83f, 0f, false, true, -107.84f, 0f)
                close()
            }
        }.build()
        return _UserCircleGear!!
    }

@Suppress("ObjectPropertyName")
private var _UserCircleGear: ImageVector? = null
