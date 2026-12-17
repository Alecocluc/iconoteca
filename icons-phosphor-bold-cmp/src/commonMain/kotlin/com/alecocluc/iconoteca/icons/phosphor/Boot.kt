package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Boot: ImageVector
    get() {
        if (_Boot != null) {
            return _Boot!!
        }
        _Boot = ImageVector.Builder(
            name = "Boot",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 104f)
                horizontalLineTo(164f)
                verticalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20.8f, 52.3f)
                curveToRelative(10.88f, 28.39f, 8.3f, 78.36f, -0.33f, 108.38f)
                arcTo(12f, 12f, 0f, false, false, 20f, 164f)
                verticalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(66.11f)
                arcToRelative(20.16f, 20.16f, 0f, false, false, 9f, -2.11f)
                lineTo(86.83f, 212f)
                horizontalLineToRelative(14.34f)
                lineToRelative(11.77f, 5.89f)
                arcToRelative(20.16f, 20.16f, 0f, false, false, 9f, 2.11f)
                horizontalLineToRelative(28.22f)
                arcToRelative(20.16f, 20.16f, 0f, false, false, 8.95f, -2.11f)
                lineTo(170.83f, 212f)
                horizontalLineToRelative(14.34f)
                lineToRelative(11.77f, 5.89f)
                arcToRelative(20.16f, 20.16f, 0f, false, false, 8.95f, 2.11f)
                horizontalLineTo(232f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(164f)
                arcTo(60.07f, 60.07f, 0f, false, false, 192f, 104f)
                close()
                moveTo(48f, 60f)
                horizontalLineToRelative(92f)
                verticalLineToRelative(44f)
                horizontalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(76f)
                arcToRelative(36.07f, 36.07f, 0f, false, true, 33.94f, 24f)
                horizontalLineTo(47.21f)
                curveTo(52.75f, 124.08f, 54.23f, 88.41f, 48f, 60f)
                close()
                moveTo(228f, 196f)
                horizontalLineTo(206.83f)
                lineToRelative(-11.77f, -5.89f)
                arcToRelative(20.16f, 20.16f, 0f, false, false, -8.95f, -2.11f)
                horizontalLineTo(169.89f)
                arcToRelative(20.16f, 20.16f, 0f, false, false, -8.95f, 2.11f)
                lineTo(149.17f, 196f)
                horizontalLineTo(122.83f)
                lineToRelative(-11.77f, -5.89f)
                arcToRelative(20.16f, 20.16f, 0f, false, false, -9f, -2.11f)
                horizontalLineTo(85.89f)
                arcToRelative(20.16f, 20.16f, 0f, false, false, -9f, 2.11f)
                lineTo(65.17f, 196f)
                horizontalLineTo(44f)
                verticalLineTo(176f)
                horizontalLineTo(228f)
                close()
            }
        }.build()
        return _Boot!!
    }

@Suppress("ObjectPropertyName")
private var _Boot: ImageVector? = null
