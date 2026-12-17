package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.DataArea20: ImageVector
    get() {
        if (_DataArea20 != null) {
            return _DataArea20!!
        }
        _DataArea20 = ImageVector.Builder(
            name = "DataArea20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.16f to Color(0xFF3BD5FF), 0.54f to Color(0xFF9C6CFE), 0.91f to Color(0xFFE656EB), start = Offset(-1.5f, 6.5f), end = Offset(20f, 19f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 17f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.81f, -0.39f)
                lineTo(10.45f, 8.9f)
                lineToRelative(-3.2f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, -0.03f)
                lineTo(3f, 8.74f)
                verticalLineTo(17f)
                horizontalLineToRelative(13f)
                close()
            }
            path(
                fill = Brush.radialGradient(0.64f to Color(0x000FAFFF), 0.96f to Color(0xFF0067BF), center = Offset(14.008f, 7.0042f), radius = 13.4536f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(16f, 17f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.81f, -0.39f)
                lineTo(10.45f, 8.9f)
                lineToRelative(-3.2f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, -0.03f)
                lineTo(3f, 8.74f)
                verticalLineTo(17f)
                horizontalLineToRelative(13f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00163697), 1f to Color(0xFF163697), start = Offset(9.5f, 15f), end = Offset(9.5f, 17f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(16f, 17f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.81f, -0.39f)
                lineTo(10.45f, 8.9f)
                lineToRelative(-3.2f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, -0.03f)
                lineTo(3f, 8.74f)
                verticalLineTo(17f)
                horizontalLineToRelative(13f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00163697), 1f to Color(0xFF163697), start = Offset(5f, 13.5f), end = Offset(3f, 13.5f), tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(16f, 17f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.81f, -0.39f)
                lineTo(10.45f, 8.9f)
                lineToRelative(-3.2f, -1.83f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, -0.03f)
                lineTo(3f, 8.74f)
                verticalLineTo(17f)
                horizontalLineToRelative(13f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF70777D), 1f to Color(0xFFB9C0C7), start = Offset(16.5f, 3f), end = Offset(2.5f, 23.85f), tileMode = TileMode.Clamp),
            ) {
                moveTo(2.75f, 2f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(12.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 15.25f)
                verticalLineTo(2.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _DataArea20!!
    }

@Suppress("ObjectPropertyName")
private var _DataArea20: ImageVector? = null
