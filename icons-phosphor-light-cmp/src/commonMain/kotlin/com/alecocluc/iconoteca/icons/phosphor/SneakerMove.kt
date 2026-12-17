package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SneakerMove: ImageVector
    get() {
        if (_SneakerMove != null) {
            return _SneakerMove!!
        }
        _SneakerMove = ImageVector.Builder(
            name = "SneakerMove",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 154f)
                arcToRelative(34f, 34f, 0f, false, true, -34f, -34f)
                verticalLineTo(95.7f)
                arcToRelative(14f, 14f, 0f, false, false, -12.79f, -13.94f)
                curveToRelative(-25.05f, -2f, -42f, -18.58f, -43.14f, -42.18f)
                arcTo(14f, 14f, 0f, false, false, 122f, 30.36f)
                lineToRelative(-8.23f, -8.23f)
                arcToRelative(13.92f, 13.92f, 0f, false, false, -19.55f, -0.24f)
                arcToRelative(1.14f, 1.14f, 0f, false, true, -0.11f, 0.11f)
                lineToRelative(-64f, 64.12f)
                arcTo(14f, 14f, 0f, false, false, 30.17f, 106f)
                lineTo(137.41f, 209.9f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 9.9f, 4.1f)
                horizontalLineTo(240f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineToRelative(-8f)
                arcTo(38f, 38f, 0f, false, false, 216f, 154f)
                close()
                moveToRelative(26f, 46f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(147.31f)
                arcToRelative(2.08f, 2.08f, 0f, false, true, -1.48f, -0.65f)
                lineTo(38.59f, 97.43f)
                arcTo(2f, 2f, 0f, false, true, 38f, 96f)
                arcToRelative(2f, 2f, 0f, false, true, 0.59f, -1.42f)
                lineToRelative(63.93f, -64f)
                arcToRelative(2f, 2f, 0f, false, true, 2.76f, 0.07f)
                lineToRelative(8.22f, 8.22f)
                arcToRelative(2f, 2f, 0f, false, true, 0.58f, 1.33f)
                horizontalLineToRelative(0f)
                curveToRelative(0.73f, 14.9f, 6.41f, 27.86f, 16.43f, 37.48f)
                curveToRelative(9.68f, 9.3f, 22.73f, 14.85f, 37.74f, 16.06f)
                arcToRelative(2f, 2f, 0f, false, true, 1.75f, 2f)
                verticalLineTo(114f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                horizontalLineToRelative(18.4f)
                arcToRelative(45.78f, 45.78f, 0f, false, false, 7.68f, 20f)
                horizontalLineTo(160f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(30.11f)
                arcTo(45.78f, 45.78f, 0f, false, false, 216f, 166f)
                arcToRelative(26f, 26f, 0f, false, true, 26f, 26f)
                close()
                moveTo(64f, 182f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(64f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveToRelative(38f, 26f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(96f)
                arcTo(6f, 6f, 0f, false, true, 102f, 208f)
                close()
            }
        }.build()
        return _SneakerMove!!
    }

@Suppress("ObjectPropertyName")
private var _SneakerMove: ImageVector? = null
