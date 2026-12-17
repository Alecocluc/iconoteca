package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Detective: ImageVector
    get() {
        if (_Detective != null) {
            return _Detective!!
        }
        _Detective = ImageVector.Builder(
            name = "Detective",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 114f)
                horizontalLineTo(219.06f)
                lineTo(171f, 47.77f)
                arcToRelative(14f, 14f, 0f, false, false, -22.16f, -0.61f)
                lineTo(135.93f, 62.08f)
                arcToRelative(1.15f, 1.15f, 0f, false, false, -0.14f, 0.17f)
                arcToRelative(10f, 10f, 0f, false, true, -15.58f, 0f)
                arcToRelative(1.15f, 1.15f, 0f, false, false, -0.14f, -0.17f)
                lineTo(107.2f, 47.16f)
                arcTo(14f, 14f, 0f, false, false, 85f, 47.77f)
                lineTo(36.94f, 114f)
                horizontalLineTo(8f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(248f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(94.75f, 54.82f)
                arcToRelative(2f, 2f, 0f, false, true, 3.15f, -0.07f)
                lineToRelative(0.15f, 0.17f)
                lineToRelative(12.86f, 14.92f)
                arcTo(21.88f, 21.88f, 0f, false, false, 128f, 78f)
                horizontalLineToRelative(0f)
                arcToRelative(21.88f, 21.88f, 0f, false, false, 17.09f, -8.16f)
                lineTo(158f, 54.92f)
                lineToRelative(0.15f, -0.17f)
                arcToRelative(2f, 2f, 0f, false, true, 3.15f, 0.07f)
                lineToRelative(43f, 59.18f)
                horizontalLineTo(51.77f)
                close()
                moveTo(180f, 146f)
                arcToRelative(34f, 34f, 0f, false, false, -33.94f, 32f)
                horizontalLineTo(109.94f)
                arcToRelative(34f, 34f, 0f, true, false, -1.44f, 12f)
                horizontalLineToRelative(39f)
                arcTo(34f, 34f, 0f, true, false, 180f, 146f)
                close()
                moveTo(76f, 202f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 76f, 202f)
                close()
                moveToRelative(104f, 0f)
                arcToRelative(22f, 22f, 0f, true, true, 22f, -22f)
                arcTo(22f, 22f, 0f, false, true, 180f, 202f)
                close()
            }
        }.build()
        return _Detective!!
    }

@Suppress("ObjectPropertyName")
private var _Detective: ImageVector? = null
