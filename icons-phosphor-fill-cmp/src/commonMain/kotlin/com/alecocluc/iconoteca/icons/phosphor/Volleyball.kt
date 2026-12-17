package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Volleyball: ImageVector
    get() {
        if (_Volleyball != null) {
            return _Volleyball!!
        }
        _Volleyball = ImageVector.Builder(
            name = "Volleyball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(87.63f, 96f)
                horizontalLineTo(181.37f)
                arcToRelative(104.18f, 104.18f, 0f, false, false, -35.78f, -78.23f)
                arcTo(88.18f, 88.18f, 0f, false, true, 215.63f, 120f)
                close()
                moveTo(44.53f, 155.87f)
                arcTo(87.95f, 87.95f, 0f, false, true, 77.27f, 56.13f)
                lineTo(94.39f, 85.78f)
                arcToRelative(104.14f, 104.14f, 0f, false, false, -49.86f, 70.09f)
                close()
                moveTo(58.9f, 182.43f)
                arcToRelative(88f, 88f, 0f, false, true, 43.49f, -82.79f)
                lineTo(118.76f, 128f)
                lineTo(77.27f, 199.87f)
                arcTo(88.62f, 88.62f, 0f, false, true, 58.9f, 182.43f)
                close()
                moveToRelative(150.84f, -21.85f)
                arcToRelative(88f, 88f, 0f, false, true, -93.49f, 3.78f)
                lineTo(132.62f, 136f)
                horizontalLineToRelative(83f)
                arcTo(87.16f, 87.16f, 0f, false, true, 209.74f, 160.58f)
                close()
            }
        }.build()
        return _Volleyball!!
    }

@Suppress("ObjectPropertyName")
private var _Volleyball: ImageVector? = null
