package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.LightbulbFilament: ImageVector
    get() {
        if (_LightbulbFilament != null) {
            return _LightbulbFilament!!
        }
        _LightbulbFilament = ImageVector.Builder(
            name = "LightbulbFilament",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 232f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(80f)
                arcTo(12f, 12f, 0f, false, true, 180f, 232f)
                close()
                moveToRelative(40f, -128f)
                arcToRelative(92.47f, 92.47f, 0f, false, true, -37f, 73.73f)
                arcToRelative(7.81f, 7.81f, 0f, false, false, -3f, 6.27f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineToRelative(-0.23f)
                arcToRelative(7.76f, 7.76f, 0f, false, false, -3.25f, -6.2f)
                arcToRelative(91.36f, 91.36f, 0f, false, true, -36.75f, -73f)
                curveTo(35.73f, 54.69f, 76f, 13.2f, 125.79f, 12f)
                arcTo(92f, 92f, 0f, false, true, 220f, 104f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(68f, 68f, 0f, false, false, -69.65f, -68f)
                curveTo(89.56f, 36.89f, 59.8f, 67.56f, 60f, 104.39f)
                arcToRelative(67.52f, 67.52f, 0f, false, false, 27.18f, 54f)
                horizontalLineToRelative(0f)
                arcTo(32.14f, 32.14f, 0f, false, true, 99.77f, 180f)
                horizontalLineTo(116f)
                verticalLineTo(149f)
                lineTo(87.51f, 120.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(128f, 127f)
                lineToRelative(23.51f, -23.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(140f, 149f)
                verticalLineToRelative(31f)
                horizontalLineToRelative(16.25f)
                arcToRelative(31.89f, 31.89f, 0f, false, true, 12.41f, -21.49f)
                arcTo(67.45f, 67.45f, 0f, false, false, 196f, 104f)
                close()
            }
        }.build()
        return _LightbulbFilament!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbFilament: ImageVector? = null
