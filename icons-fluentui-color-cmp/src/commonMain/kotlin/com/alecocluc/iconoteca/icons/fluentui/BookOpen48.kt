package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.BookOpen48: ImageVector
    get() {
        if (_BookOpen48 != null) {
            return _BookOpen48!!
        }
        _BookOpen48 = ImageVector.Builder(
            name = "BookOpen48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(11.25f, 13.99f), end = Offset(17.19f, 48.12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 9.73f)
                arcTo(5.48f, 5.48f, 0f, false, false, 20f, 8f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(26f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(13f)
                curveToRelative(1.58f, 0f, 3f, -0.66f, 4f, -1.73f)
                lineTo(25f, 23f)
                lineTo(24f, 9.73f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF20AC9D), 1f to Color(0xFF2052CB), start = Offset(36.75f, 13.99f), end = Offset(30.81f, 48.12f), tileMode = TileMode.Clamp),
            ) {
                moveTo(24f, 9.73f)
                arcTo(5.48f, 5.48f, 0f, false, true, 28f, 8f)
                horizontalLineToRelative(13f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(26f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(28f)
                curveToRelative(-1.58f, 0f, -3f, -0.66f, -4f, -1.73f)
                lineTo(23f, 23f)
                lineToRelative(1f, -13.27f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB6EFFF), 0.85f to Color(0xFF58AAFE), start = Offset(4f, 6.87f), end = Offset(56.02f, 31.28f), tileMode = TileMode.Clamp),
            ) {
                moveTo(6.5f, 9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(15f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                lineToRelative(0.5f, 15f)
                lineTo(24f, 34f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(9f)
                close()
            }
            path(
                fill = Brush.linearGradient(0.12f to Color(0xFF9DEAFF), 0.62f to Color(0xFF4894FE), start = Offset(35.25f, 9.38f), end = Offset(7.22f, 14.88f), tileMode = TileMode.Clamp),
            ) {
                moveTo(41.5f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-15f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(34f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(13f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _BookOpen48!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen48: ImageVector? = null
