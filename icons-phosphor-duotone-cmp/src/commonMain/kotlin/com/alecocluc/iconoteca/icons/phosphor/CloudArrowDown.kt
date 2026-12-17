package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CloudArrowDown: ImageVector
    get() {
        if (_CloudArrowDown != null) {
            return _CloudArrowDown!!
        }
        _CloudArrowDown = ImageVector.Builder(
            name = "CloudArrowDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 128f)
                arcToRelative(80f, 80f, 0f, false, true, -80f, 80f)
                horizontalLineTo(72f)
                arcTo(56f, 56f, 0f, true, true, 85.92f, 97.74f)
                lineToRelative(0f, 0.1f)
                arcTo(80f, 80f, 0f, false, true, 240f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 128f)
                arcToRelative(87.34f, 87.34f, 0f, false, true, -17.6f, 52.81f)
                arcToRelative(8f, 8f, 0f, true, true, -12.8f, -9.62f)
                arcTo(71.34f, 71.34f, 0f, false, false, 232f, 128f)
                arcToRelative(72f, 72f, 0f, false, false, -144f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(88f, 88f, 0f, false, true, 3.29f, -23.88f)
                curveTo(74.2f, 104f, 73.1f, 104f, 72f, 104f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, 96f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(72f)
                arcTo(64f, 64f, 0f, true, true, 81.29f, 88.68f)
                arcTo(88f, 88f, 0f, false, true, 248f, 128f)
                close()
                moveToRelative(-69.66f, 42.34f)
                lineTo(160f, 188.69f)
                verticalLineTo(128f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(60.69f)
                lineToRelative(-18.34f, -18.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, -11.32f)
                close()
            }
        }.build()
        return _CloudArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowDown: ImageVector? = null
