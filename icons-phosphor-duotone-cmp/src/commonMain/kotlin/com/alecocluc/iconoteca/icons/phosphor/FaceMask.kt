package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FaceMask: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 77.09f)
                verticalLineToRelative(59.06f)
                curveToRelative(0f, 51.51f, -74.44f, 69.18f, -86.39f, 71.68f)
                arcToRelative(7.6f, 7.6f, 0f, false, true, -3.22f, 0f)
                curveToRelative(-12f, -2.5f, -86.39f, -20.17f, -86.39f, -71.68f)
                verticalLineTo(77.09f)
                arcToRelative(8f, 8f, 0f, false, true, 5.27f, -7.52f)
                lineToRelative(80f, -29.09f)
                arcToRelative(8f, 8f, 0f, false, true, 5.46f, 0f)
                lineToRelative(80f, 29.09f)
                arcTo(8f, 8f, 0f, false, true, 216f, 77.09f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 104f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(80f)
                arcTo(8f, 8f, 0f, false, true, 176f, 104f)
                close()
                moveToRelative(-8f, 24f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(88f, -24f)
                verticalLineToRelative(24f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineToRelative(-5.13f)
                curveToRelative(-6.54f, 14.44f, -19.26f, 27.12f, -37.7f, 37.36f)
                curveToRelative(-21f, 11.68f, -43.52f, 17f, -49.92f, 18.3f)
                arcToRelative(15.7f, 15.7f, 0f, false, true, -6.5f, 0f)
                curveToRelative(-6.4f, -1.34f, -28.9f, -6.62f, -49.92f, -18.3f)
                curveTo(56.39f, 187.12f, 43.67f, 174.44f, 37.13f, 160f)
                horizontalLineTo(32f)
                arcTo(32f, 32f, 0f, false, true, 0f, 128f)
                verticalLineTo(104f)
                arcTo(32f, 32f, 0f, false, true, 32f, 72f)
                horizontalLineToRelative(0.85f)
                arcToRelative(16f, 16f, 0f, false, true, 9.68f, -10f)
                lineToRelative(80f, -29.09f)
                arcToRelative(16.06f, 16.06f, 0f, false, true, 10.94f, 0f)
                lineToRelative(80f, 29.09f)
                arcToRelative(16f, 16f, 0f, false, true, 9.68f, 10f)
                horizontalLineTo(224f)
                arcTo(32f, 32f, 0f, false, true, 256f, 104f)
                close()
                moveTo(32.53f, 144f)
                arcToRelative(59.94f, 59.94f, 0f, false, true, -0.53f, -7.85f)
                verticalLineTo(88f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                close()
                moveTo(208f, 136.15f)
                verticalLineTo(77.09f)
                lineTo(128f, 48f)
                lineTo(48f, 77.09f)
                verticalLineToRelative(59.06f)
                curveToRelative(0f, 45.76f, 71.84f, 62.13f, 80f, 63.85f)
                curveTo(136.16f, 198.28f, 208f, 181.91f, 208f, 136.15f)
                close()
                moveTo(240f, 104f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                verticalLineToRelative(48.15f)
                arcToRelative(59.94f, 59.94f, 0f, false, true, -0.53f, 7.85f)
                horizontalLineTo(224f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                close()
            }
        }.build()
        return _FaceMask!!
    }

@Suppress("ObjectPropertyName")
private var _FaceMask: ImageVector? = null
