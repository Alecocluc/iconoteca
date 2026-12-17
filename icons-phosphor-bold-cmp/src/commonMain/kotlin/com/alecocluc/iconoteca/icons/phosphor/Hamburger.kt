package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Hamburger: ImageVector
    get() {
        if (_Hamburger != null) {
            return _Hamburger!!
        }
        _Hamburger = ImageVector.Builder(
            name = "Hamburger",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.9f, 152.72f)
                lineToRelative(-39.7f, 14.44f)
                lineToRelative(-35.74f, -14.3f)
                arcToRelative(12f, 12f, 0f, false, false, -8.92f, 0f)
                lineTo(108f, 167.08f)
                lineTo(72.46f, 152.86f)
                arcToRelative(12f, 12f, 0f, false, false, -8.56f, -0.14f)
                lineToRelative(-44f, 16f)
                arcToRelative(12f, 12f, 0f, false, false, 8.2f, 22.56f)
                lineToRelative(8.12f, -2.95f)
                arcTo(44.06f, 44.06f, 0f, false, false, 80f, 228f)
                horizontalLineToRelative(96f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                verticalLineToRelative(-2.87f)
                lineToRelative(16.1f, -5.85f)
                arcToRelative(12f, 12f, 0f, false, false, -8.2f, -22.56f)
                close()
                moveTo(176f, 204f)
                horizontalLineTo(80f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineToRelative(-4.32f)
                lineToRelative(7.8f, -2.84f)
                lineToRelative(35.74f, 14.3f)
                arcToRelative(12f, 12f, 0f, false, false, 8.92f, 0f)
                lineTo(148f, 176.92f)
                lineToRelative(35.54f, 14.22f)
                arcToRelative(12f, 12f, 0f, false, false, 8.56f, 0.14f)
                lineToRelative(2.89f, -1.06f)
                arcTo(20f, 20f, 0f, false, true, 176f, 204f)
                close()
                moveTo(12f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(24f)
                arcTo(12f, 12f, 0f, false, true, 12f, 128f)
                close()
                moveToRelative(36.2f, -24f)
                horizontalLineTo(207.8f)
                arcToRelative(20.36f, 20.36f, 0f, false, false, 16.38f, -8.29f)
                arcToRelative(19.59f, 19.59f, 0f, false, false, 2.88f, -17.65f)
                curveTo(216.12f, 43.88f, 175.39f, 20f, 128f, 20f)
                reflectiveCurveTo(39.89f, 43.87f, 28.94f, 78.05f)
                arcTo(19.56f, 19.56f, 0f, false, false, 31.82f, 95.7f)
                arcTo(20.32f, 20.32f, 0f, false, false, 48.2f, 104f)
                close()
                moveTo(128f, 44f)
                curveToRelative(33.7f, 0f, 63.61f, 14.85f, 74f, 36f)
                horizontalLineTo(54f)
                curveTo(64.4f, 58.85f, 94.31f, 44f, 128f, 44f)
                close()
            }
        }.build()
        return _Hamburger!!
    }

@Suppress("ObjectPropertyName")
private var _Hamburger: ImageVector? = null
