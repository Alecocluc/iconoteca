package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Sword: ImageVector
    get() {
        if (_Sword != null) {
            return _Sword!!
        }
        _Sword = ImageVector.Builder(
            name = "Sword",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 28f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -9.51f, 4.68f)
                lineToRelative(-61.23f, 79.6f)
                lineToRelative(-6.42f, -6.42f)
                arcToRelative(20f, 20f, 0f, false, false, -28.29f, 0f)
                lineTo(29.86f, 122.55f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.29f)
                horizontalLineToRelative(0f)
                lineTo(45f, 166f)
                lineTo(23.86f, 187.17f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 28.28f)
                lineToRelative(16.69f, 16.69f)
                arcToRelative(20f, 20f, 0f, false, false, 28.28f, 0f)
                lineTo(90f, 211f)
                lineToRelative(15.17f, 15.16f)
                arcToRelative(20f, 20f, 0f, false, false, 28.29f, 0f)
                lineToRelative(16.69f, -16.69f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, -28.3f)
                lineToRelative(-6.42f, -6.41f)
                lineToRelative(79.6f, -61.23f)
                arcTo(12f, 12f, 0f, false, false, 228f, 104f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 216f, 28f)
                close()
                moveTo(54.69f, 212.34f)
                lineToRelative(-11f, -11f)
                lineTo(62f, 183f)
                lineToRelative(11f, 11f)
                close()
                moveToRelative(64.61f, -6f)
                lineTo(49.65f, 136.7f)
                lineToRelative(11.05f, -11f)
                lineToRelative(69.65f, 69.65f)
                close()
                moveTo(204f, 98.09f)
                lineToRelative(-77.39f, 59.53f)
                lineTo(121f, 152f)
                lineToRelative(47.51f, -47.5f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineTo(104f, 135f)
                lineToRelative(-5.63f, -5.63f)
                lineTo(157.91f, 52f)
                horizontalLineTo(204f)
                close()
            }
        }.build()
        return _Sword!!
    }

@Suppress("ObjectPropertyName")
private var _Sword: ImageVector? = null
