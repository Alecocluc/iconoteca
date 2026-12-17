package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.EmojiSymbols: ImageVector
    get() {
        if (_EmojiSymbols != null) {
            return _EmojiSymbols!!
        }
        _EmojiSymbols = ImageVector.Builder(
            name = "EmojiSymbols",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(3f, 9f)
                horizontalLineToRelative(2f)
                verticalLineTo(7f)
                horizontalLineToRelative(3f)
                verticalLineTo(5f)
                horizontalLineTo(3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(6.404f, 9.182f)
                lineToRelative(7.778f, -7.778f)
                lineToRelative(1.414f, 1.414f)
                lineToRelative(-7.778f, 7.778f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 14.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 19.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.5f, 11f)
                arcTo(2.5f, 2.5f, 0f, false, false, 18f, 8.5f)
                verticalLineTo(4f)
                horizontalLineToRelative(3f)
                verticalLineTo(2f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(4.51f)
                curveToRelative(-0.42f, -0.32f, -0.93f, -0.51f, -1.5f, -0.51f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(-5.76f, 4.96f)
                lineToRelative(-1.41f, 1.41f)
                lineToRelative(-0.71f, -0.71f)
                lineToRelative(0.35f, -0.35f)
                arcToRelative(2.499f, 2.499f, 0f, false, false, -1.77f, -4.27f)
                arcToRelative(2.499f, 2.499f, 0f, false, false, -1.77f, 4.27f)
                lineToRelative(0.35f, 0.35f)
                lineToRelative(-1.06f, 1.06f)
                curveToRelative(-0.98f, 0.98f, -0.98f, 2.56f, 0f, 3.54f)
                curveToRelative(0.5f, 0.5f, 1.14f, 0.74f, 1.78f, 0.74f)
                reflectiveCurveToRelative(1.28f, -0.24f, 1.77f, -0.73f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(1.41f, 1.41f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-1.41f, -1.41f)
                lineToRelative(1.41f, -1.41f)
                lineToRelative(-1.41f, -1.43f)
                close()
                moveTo(5.85f, 14.2f)
                curveToRelative(0.12f, -0.12f, 0.26f, -0.15f, 0.35f, -0.15f)
                reflectiveCurveToRelative(0.23f, 0.03f, 0.35f, 0.15f)
                curveToRelative(0.19f, 0.2f, 0.19f, 0.51f, 0f, 0.71f)
                lineToRelative(-0.35f, 0.35f)
                lineToRelative(-0.35f, -0.36f)
                arcToRelative(0.501f, 0.501f, 0f, false, true, 0f, -0.7f)
                close()
                moveToRelative(0f, 5.65f)
                curveToRelative(-0.12f, 0.12f, -0.26f, 0.15f, -0.35f, 0.15f)
                reflectiveCurveToRelative(-0.23f, -0.03f, -0.35f, -0.15f)
                arcToRelative(0.513f, 0.513f, 0f, false, true, 0f, -0.71f)
                lineToRelative(1.06f, -1.06f)
                lineToRelative(0.71f, 0.71f)
                lineToRelative(-1.07f, 1.06f)
                close()
            }
        }.build()
        return _EmojiSymbols!!
    }

@Suppress("ObjectPropertyName")
private var _EmojiSymbols: ImageVector? = null
