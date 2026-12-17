package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TileMode
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Color.Calendar16: ImageVector
    get() {
        if (_Calendar16 != null) {
            return _Calendar16!!
        }
        _Calendar16 = ImageVector.Builder(
            name = "Calendar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = Brush.linearGradient(0f to Color(0xFFB3E0FF), 1f to Color(0xFFB3E0FF), start = Offset(10.17f, 15.17f), end = Offset(6.67f, 5f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 11.5f)
                verticalLineToRelative(-6f)
                lineToRelative(-6f, -1f)
                lineToRelative(-6f, 1f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0x00DCF8FF), 1f to Color(0xB2FF6CE8), start = Offset(9.29f, 8.39f), end = Offset(11.02f, 16.15f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 11.5f)
                verticalLineToRelative(-6f)
                lineToRelative(-6f, -1f)
                lineToRelative(-6f, 1f)
                verticalLineToRelative(6f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 14f)
                horizontalLineToRelative(7f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0078D4), 1f to Color(0xFF0067BF), start = Offset(7.36f, 7.04f), end = Offset(8.57f, 15.04f), tileMode = TileMode.Clamp),
            ) {
                moveTo(5.25f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveTo(6f, 10.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(8f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 8f, 9f)
                close()
                moveToRelative(0.75f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(2f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
            path(
                fill = Brush.linearGradient(0f to Color(0xFF0094F0), 1f to Color(0xFF2764E7), start = Offset(2f, 2f), end = Offset(12.55f, -0.84f), tileMode = TileMode.Clamp),
            ) {
                moveTo(14f, 4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 11.5f, 2f)
                horizontalLineToRelative(-7f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 4.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(12f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _Calendar16!!
    }

@Suppress("ObjectPropertyName")
private var _Calendar16: ImageVector? = null
