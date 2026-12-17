package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Tote: ImageVector
    get() {
        if (_Tote != null) {
            return _Tote!!
        }
        _Tote = ImageVector.Builder(
            name = "Tote",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239f, 66.75f)
                arcToRelative(20.12f, 20.12f, 0f, false, false, -15f, -6.75f)
                horizontalLineTo(179.83f)
                arcTo(52f, 52f, 0f, false, false, 76.17f, 60f)
                horizontalLineTo(32.08f)
                arcTo(20f, 20f, 0f, false, false, 12.14f, 82.35f)
                lineToRelative(14.25f, 120f)
                arcTo(20.06f, 20.06f, 0f, false, false, 46.33f, 220f)
                horizontalLineTo(209.67f)
                arcToRelative(20.06f, 20.06f, 0f, false, false, 19.94f, -17.65f)
                lineToRelative(14.25f, -120f)
                arcTo(20f, 20f, 0f, false, false, 239f, 66.75f)
                close()
                moveTo(128f, 36f)
                arcToRelative(28f, 28f, 0f, false, true, 27.71f, 24f)
                horizontalLineTo(100.29f)
                arcTo(28f, 28f, 0f, false, true, 128f, 36f)
                close()
                moveToRelative(78.19f, 160f)
                horizontalLineTo(49.81f)
                lineTo(36.5f, 84f)
                horizontalLineTo(76f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(84f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(84f)
                horizontalLineToRelative(39.5f)
                close()
            }
        }.build()
        return _Tote!!
    }

@Suppress("ObjectPropertyName")
private var _Tote: ImageVector? = null
