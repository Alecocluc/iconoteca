package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Synagogue: ImageVector
    get() {
        if (_Synagogue != null) {
            return _Synagogue!!
        }
        _Synagogue = ImageVector.Builder(
            name = "Synagogue",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 54.34f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(54.34f)
                arcTo(32.06f, 32.06f, 0f, false, false, 164f, 84f)
                verticalLineToRelative(26.75f)
                lineTo(140f, 97f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(97f)
                lineTo(92f, 110.75f)
                verticalLineTo(84f)
                arcTo(32.06f, 32.06f, 0f, false, false, 72f, 54.34f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(54.34f)
                arcTo(32.06f, 32.06f, 0f, false, false, 28f, 84f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(84f)
                arcTo(32.06f, 32.06f, 0f, false, false, 208f, 54.34f)
                close()
                moveTo(128f, 160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(32f)
                horizontalLineTo(92f)
                verticalLineTo(138.39f)
                lineToRelative(36f, -20.57f)
                lineToRelative(36f, 20.57f)
                verticalLineTo(204f)
                horizontalLineTo(140f)
                verticalLineTo(172f)
                arcTo(12f, 12f, 0f, false, false, 128f, 160f)
                close()
                moveTo(52f, 84f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineTo(52f)
                close()
                moveToRelative(136f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(16f)
                horizontalLineTo(188f)
                close()
                moveTo(52f, 124f)
                horizontalLineTo(68f)
                verticalLineToRelative(80f)
                horizontalLineTo(52f)
                close()
                moveToRelative(136f, 80f)
                verticalLineTo(124f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(80f)
                close()
            }
        }.build()
        return _Synagogue!!
    }

@Suppress("ObjectPropertyName")
private var _Synagogue: ImageVector? = null
