package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Lightbulb: ImageVector
    get() {
        if (_Lightbulb != null) {
            return _Lightbulb!!
        }
        _Lightbulb = ImageVector.Builder(
            name = "Lightbulb",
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
                arcToRelative(91.51f, 91.51f, 0f, false, true, -35.17f, 72.35f)
                arcTo(12.26f, 12.26f, 0f, false, false, 180f, 186f)
                verticalLineToRelative(2f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(96f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineToRelative(-2f)
                arcToRelative(12f, 12f, 0f, false, false, -4.7f, -9.51f)
                arcTo(91.57f, 91.57f, 0f, false, true, 36f, 104.52f)
                curveTo(35.73f, 54.69f, 76f, 13.2f, 125.79f, 12f)
                arcTo(92f, 92f, 0f, false, true, 220f, 104f)
                close()
                moveToRelative(-24f, 0f)
                arcToRelative(68f, 68f, 0f, false, false, -69.65f, -68f)
                curveTo(89.56f, 36.88f, 59.8f, 67.55f, 60f, 104.38f)
                arcToRelative(67.71f, 67.71f, 0f, false, false, 26.1f, 53.19f)
                arcTo(35.87f, 35.87f, 0f, false, true, 100f, 184f)
                horizontalLineToRelative(56.1f)
                arcTo(36.13f, 36.13f, 0f, false, true, 170f, 157.49f)
                arcTo(67.68f, 67.68f, 0f, false, false, 196f, 104f)
                close()
                moveToRelative(-20.07f, -5.32f)
                arcToRelative(48.5f, 48.5f, 0f, false, false, -31.91f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -8f, 22.62f)
                arcToRelative(24.31f, 24.31f, 0f, false, true, 16.09f, 20f)
                arcToRelative(12f, 12f, 0f, false, false, 23.86f, -2.64f)
                close()
            }
        }.build()
        return _Lightbulb!!
    }

@Suppress("ObjectPropertyName")
private var _Lightbulb: ImageVector? = null
