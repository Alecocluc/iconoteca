package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FaceMask: ImageVector
    get() {
        if (_FaceMask != null) {
            return _FaceMask!!
        }
        _FaceMask = ImageVector.Builder(
            name = "FaceMask",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(88f, 88f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveToRelative(80f, 40f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(88f, -24f)
                verticalLineToRelative(24f)
                arcToRelative(36.05f, 36.05f, 0f, false, true, -36f, 36f)
                horizontalLineToRelative(-6.1f)
                curveToRelative(-6.46f, 13.92f, -18f, 26.18f, -34.19f, 36.24f)
                curveToRelative(-19.14f, 11.86f, -39.34f, 17.4f, -47.13f, 19.23f)
                arcToRelative(20.05f, 20.05f, 0f, false, true, -9.16f, 0f)
                curveToRelative(-12f, -2.83f, -63.7f, -17f, -81.42f, -55.47f)
                horizontalLineTo(36f)
                arcTo(36.05f, 36.05f, 0f, false, true, 0f, 128f)
                verticalLineTo(104f)
                arcToRelative(36.05f, 36.05f, 0f, false, true, 36f, -36f)
                horizontalLineToRelative(2.08f)
                arcToRelative(19.92f, 19.92f, 0f, false, true, 10.49f, -9.67f)
                lineToRelative(72f, -28.82f)
                arcToRelative(19.89f, 19.89f, 0f, false, true, 14.86f, 0f)
                lineToRelative(72f, 28.82f)
                arcToRelative(19.92f, 19.92f, 0f, false, true, 10.49f, 9.67f)
                horizontalLineTo(220f)
                arcTo(36.05f, 36.05f, 0f, false, true, 256f, 104f)
                close()
                moveTo(36.11f, 140f)
                curveToRelative(-0.06f, -1.27f, -0.11f, -2.55f, -0.11f, -3.85f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                close()
                moveTo(196f, 79.55f)
                lineTo(128f, 52.33f)
                lineTo(60f, 79.55f)
                verticalLineToRelative(56.59f)
                curveToRelative(0f, 17.09f, 9.73f, 31.78f, 28.92f, 43.68f)
                curveToRelative(15.73f, 9.75f, 32.92f, 14.54f, 39.08f, 16.05f)
                curveToRelative(6.16f, -1.51f, 23.35f, -6.3f, 39.08f, -16.05f)
                curveToRelative(19.19f, -11.9f, 28.92f, -26.59f, 28.92f, -43.68f)
                close()
                moveTo(232f, 104f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                verticalLineToRelative(44.19f)
                curveToRelative(0f, 1.29f, 0f, 2.57f, -0.12f, 3.85f)
                horizontalLineTo(220f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                close()
            }
        }.build()
        return _FaceMask!!
    }

@Suppress("ObjectPropertyName")
private var _FaceMask: ImageVector? = null
