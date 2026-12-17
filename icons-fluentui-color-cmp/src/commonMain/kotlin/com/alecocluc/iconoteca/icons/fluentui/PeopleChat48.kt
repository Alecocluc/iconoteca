package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.PeopleChat48: ImageVector
    get() {
        if (_PeopleChat48 != null) {
            return _PeopleChat48!!
        }
        _PeopleChat48 = ImageVector.Builder(
            name = "PeopleChat48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(9.18f, 26.86f), end = Offset(13.99f, 41.1f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 28.75f)
                verticalLineTo(30f)
                reflectiveCurveToRelative(0f, 9f, 13f, 9f)
                reflectiveCurveToRelative(13f, -9f, 13f, -9f)
                verticalLineToRelative(-1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 25f)
                horizontalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00885EDB), 1f to Color(0xFFE362F8), start = Offset(16f, 23.33f), end = Offset(22.75f, 46.75f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.75f, 25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 28.75f)
                verticalLineTo(30f)
                reflectiveCurveToRelative(0f, 9f, 13f, 9f)
                reflectiveCurveToRelative(13f, -9f, 13f, -9f)
                verticalLineToRelative(-1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 25f)
                horizontalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF30116E), 0.27f to Color(0xCF30116E), 1f to Color(0x0030116E), center = Offset(29f, 35f), radius = 12.5399f, tileMode = TileMode.Clamp),
                fillAlpha = 0.5f,
            ) {
                moveTo(6.75f, 25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 3f, 28.75f)
                verticalLineTo(30f)
                reflectiveCurveToRelative(0f, 9f, 13f, 9f)
                reflectiveCurveToRelative(13f, -9f, 13f, -9f)
                verticalLineToRelative(-1.25f)
                arcTo(3.75f, 3.75f, 0f, false, false, 25.25f, 25f)
                horizontalLineTo(6.75f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFF9C6CFE), 1f to Color(0xFF7A41DC), start = Offset(30.85f, 11.6f), end = Offset(36.97f, 21.36f), tileMode = TileMode.Clamp),
            ) {
                moveTo(34f, 22f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.13f to Color(0xFFBD96FF), 1f to Color(0xFF9C6CFE), start = Offset(11.8f, 8.13f), end = Offset(19.96f, 21.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(16f, 22f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0FAFFF), 1f to Color(0xFFCC23D1), start = Offset(23.79f, 28.13f), end = Offset(42.99f, 60.87f), tileMode = TileMode.Clamp),
            ) {
                moveTo(45f, 35f)
                arcToRelative(11f, 11f, 0f, true, false, -20.66f, 5.26f)
                lineToRelative(-1.3f, 4.52f)
                arcToRelative(0.96f, 0.96f, 0f, false, false, 1.18f, 1.18f)
                lineToRelative(4.52f, -1.3f)
                arcTo(11f, 11f, 0f, false, false, 45f, 35f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFFDFDFD), 1f to Color(0xFFCCEAFF), start = Offset(29.87f, 32.11f), end = Offset(30.48f, 38.63f), tileMode = TileMode.Clamp),
            ) {
                moveTo(30f, 32f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(-1f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
            }
        }.build()
        return _PeopleChat48!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat48: ImageVector? = null
