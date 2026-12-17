package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BookContacts32: ImageVector
    get() {
        if (_BookContacts32 != null) {
            return _BookContacts32!!
        }
        _BookContacts32 = ImageVector.Builder(
            name = "BookContacts32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 0.72f to Color(0xFF58AAFE), start = Offset(15.57f, 28.2f), end = Offset(15.57f, 25f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6f, 25f)
                horizontalLineToRelative(20.69f)
                reflectiveCurveToRelative(-0.69f, 0.4f, -0.69f, 2f)
                reflectiveCurveToRelative(0.69f, 2f, 0.69f, 2f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineToRelative(-1f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(12.83f, 7.24f), end = Offset(17.08f, 37.41f), tileMode = TileMode.Clamp),
            ) {
                moveTo(9f, 28f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                horizontalLineToRelative(18.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF171155), 1f to Color(0x004A43CB), center = Offset(16f, 18.5f), radius = 8.5f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 28f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                horizontalLineToRelative(18.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = Brush.radialGradient(0f to Color(0xFF171155), 1f to Color(0x004A43CB), center = Offset(17f, 10.5f), radius = 3.5f, tileMode = TileMode.Clamp),
                fillAlpha = 0.3f,
            ) {
                moveTo(9f, 28f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                horizontalLineToRelative(18.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(9f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(17f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF9DEAFF), 1f to Color(0xFFFFFFFF), start = Offset(24.25f, 32.57f), end = Offset(0.71f, -2.61f), tileMode = TileMode.Clamp),
                fillAlpha = 0.9f,
            ) {
                moveTo(19f, 10.5f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(2.5f, 6.75f)
                curveToRelative(0f, 1.87f, -1.57f, 3.75f, -5.5f, 3.75f)
                curveToRelative(-3.93f, 0f, -5.5f, -1.88f, -5.5f, -3.75f)
                verticalLineToRelative(-0.2f)
                curveToRelative(0f, -1.13f, 0.92f, -2.05f, 2.05f, -2.05f)
                horizontalLineToRelative(6.9f)
                curveToRelative(1.13f, 0f, 2.05f, 0.92f, 2.05f, 2.04f)
                verticalLineToRelative(0.21f)
                close()
            }
        }.build()
        return _BookContacts32!!
    }

@Suppress("ObjectPropertyName")
private var _BookContacts32: ImageVector? = null
