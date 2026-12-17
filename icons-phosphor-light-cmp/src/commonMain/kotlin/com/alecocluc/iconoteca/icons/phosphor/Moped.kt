package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Moped: ImageVector
    get() {
        if (_Moped != null) {
            return _Moped!!
        }
        _Moped = ImageVector.Builder(
            name = "Moped",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 130f)
                arcToRelative(37.72f, 37.72f, 0f, false, false, -7.56f, 0.76f)
                lineTo(173.62f, 37.89f)
                arcTo(6f, 6f, 0f, false, false, 168f, 34f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(27.84f)
                lineToRelative(33.37f, 89f)
                arcToRelative(38.08f, 38.08f, 0f, false, false, -18.73f, 27f)
                horizontalLineTo(135.16f)
                lineTo(109.62f, 93.89f)
                arcTo(6f, 6f, 0f, false, false, 104f, 90f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(34f)
                verticalLineToRelative(16.67f)
                arcTo(54.12f, 54.12f, 0f, false, false, 2f, 168f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineTo(18.48f)
                arcToRelative(38f, 38f, 0f, false, false, 75f, 0f)
                horizontalLineToRelative(85f)
                arcTo(38f, 38f, 0f, true, false, 216f, 130f)
                close()
                moveTo(42f, 128.39f)
                arcToRelative(6f, 6f, 0f, false, false, 4f, -5.66f)
                verticalLineTo(102f)
                horizontalLineTo(99.84f)
                lineToRelative(22.5f, 60f)
                horizontalLineTo(14.43f)
                arcTo(42.07f, 42.07f, 0f, false, true, 42f, 128.39f)
                close()
                moveTo(56f, 194f)
                arcToRelative(26f, 26f, 0f, false, true, -25.29f, -20f)
                horizontalLineTo(81.29f)
                arcTo(26f, 26f, 0f, false, true, 56f, 194f)
                close()
                moveToRelative(160f, 0f)
                arcToRelative(26f, 26f, 0f, false, true, -14.5f, -47.57f)
                lineToRelative(8.88f, 23.68f)
                arcToRelative(6f, 6f, 0f, false, false, 11.24f, -4.22f)
                lineToRelative(-8.88f, -23.68f)
                arcTo(26.91f, 26.91f, 0f, false, true, 216f, 142f)
                arcToRelative(26f, 26f, 0f, false, true, 0f, 52f)
                close()
            }
        }.build()
        return _Moped!!
    }

@Suppress("ObjectPropertyName")
private var _Moped: ImageVector? = null
