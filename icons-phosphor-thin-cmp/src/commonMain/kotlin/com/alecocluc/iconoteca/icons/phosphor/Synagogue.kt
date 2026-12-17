package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Synagogue: ImageVector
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
                moveTo(204f, 60.4f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(60.4f)
                arcTo(20f, 20f, 0f, false, false, 180f, 80f)
                verticalLineToRelative(49.11f)
                lineToRelative(-48f, -27.43f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(29.68f)
                lineTo(76f, 129.11f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 60f, 60.4f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(60.4f)
                arcTo(20f, 20f, 0f, false, false, 36f, 80f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 204f, 60.4f)
                close()
                moveTo(200f, 68f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(28f)
                horizontalLineTo(188f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 200f, 68f)
                close()
                moveTo(56f, 68f)
                arcTo(12f, 12f, 0f, false, true, 68f, 80f)
                verticalLineToRelative(28f)
                horizontalLineTo(44f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 56f, 68f)
                close()
                moveTo(44f, 116f)
                horizontalLineTo(68f)
                verticalLineToRelative(96f)
                horizontalLineTo(44f)
                close()
                moveToRelative(84f, 40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(36f)
                horizontalLineTo(76f)
                verticalLineTo(138.32f)
                lineToRelative(52f, -29.71f)
                lineToRelative(52f, 29.71f)
                verticalLineTo(212f)
                horizontalLineTo(148f)
                verticalLineTo(176f)
                arcTo(20f, 20f, 0f, false, false, 128f, 156f)
                close()
                moveToRelative(60f, 56f)
                verticalLineTo(116f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(96f)
                close()
            }
        }.build()
        return _Synagogue!!
    }

@Suppress("ObjectPropertyName")
private var _Synagogue: ImageVector? = null
