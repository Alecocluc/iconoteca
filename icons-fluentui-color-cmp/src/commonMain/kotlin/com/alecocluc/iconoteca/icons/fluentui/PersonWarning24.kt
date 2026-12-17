package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PersonWarning24: ImageVector
    get() {
        if (_PersonWarning24 != null) {
            return _PersonWarning24!!
        }
        _PersonWarning24 = ImageVector.Builder(
            name = "PersonWarning24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(7.81f, 15.06f), end = Offset(10.39f, 23.32f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 14f)
                curveTo(19f, 14f, 20f, 15f, 20f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.51f, 1.6f)
                curveTo(17.94f, 20.93f, 15.42f, 22f, 12f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15f, 5f, 14f, 6.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(12f, 13.05f), end = Offset(15.62f, 26.57f), tileMode = TileMode.Clamp),
            ) {
                moveTo(17.75f, 14f)
                curveTo(19f, 14f, 20f, 15f, 20f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.51f, 1.6f)
                curveTo(17.94f, 20.93f, 15.42f, 22f, 12f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15f, 5f, 14f, 6.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xBF0A1852), 1f to Color(0x000A1852), center = Offset(15.5f, 23.5f), radius = 13.6565f, tileMode = TileMode.Clamp),
                fillAlpha = 0.75f,
            ) {
                moveTo(17.75f, 14f)
                curveTo(19f, 14f, 20f, 15f, 20f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, -0.18f, 1.13f, -0.51f, 1.6f)
                curveTo(17.94f, 20.93f, 15.42f, 22f, 12f, 22f)
                reflectiveCurveToRelative(-5.94f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15f, 5f, 14f, 6.24f, 14f)
                horizontalLineToRelative(11.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(9.38f, 3.33f), end = Offset(14.47f, 11.47f), tileMode = TileMode.Clamp),
            ) {
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFFCD0F), 1f to Color(0xFFFE8401), start = Offset(13.72f, 10.28f), end = Offset(20.94f, 24.03f), tileMode = TileMode.Clamp),
            ) {
                moveToRelative(16.16f, 12.83f)
                lineToRelative(-4f, 8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 13.51f, 23f)
                horizontalLineToRelative(8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.33f, -2.17f)
                lineToRelative(-4f, -8f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.68f, 0f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF4A4A4A), 1f to Color(0xFF212121), start = Offset(16.17f, 15f), end = Offset(19.38f, 20.7f), tileMode = TileMode.Clamp),
            ) {
                moveTo(18f, 15.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _PersonWarning24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWarning24: ImageVector? = null
