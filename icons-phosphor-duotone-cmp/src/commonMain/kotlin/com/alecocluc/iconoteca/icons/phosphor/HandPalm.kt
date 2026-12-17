package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.HandPalm: ImageVector
    get() {
        if (_HandPalm != null) {
            return _HandPalm!!
        }
        _HandPalm = ImageVector.Builder(
            name = "HandPalm",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 116f)
                verticalLineToRelative(36f)
                arcToRelative(80f, 80f, 0f, false, true, -160f, 0f)
                verticalLineTo(76f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineTo(44f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineTo(60f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 88f)
                arcToRelative(27.75f, 27.75f, 0f, false, false, -12f, 2.71f)
                verticalLineTo(60f)
                arcToRelative(28f, 28f, 0f, false, false, -41.36f, -24.6f)
                arcTo(28f, 28f, 0f, false, false, 80f, 44f)
                verticalLineToRelative(6.71f)
                arcTo(27.75f, 27.75f, 0f, false, false, 68f, 48f)
                arcTo(28f, 28f, 0f, false, false, 40f, 76f)
                verticalLineToRelative(76f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                verticalLineTo(116f)
                arcTo(28f, 28f, 0f, false, false, 188f, 88f)
                close()
                moveToRelative(12f, 64f)
                arcToRelative(72f, 72f, 0f, false, true, -144f, 0f)
                verticalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(44f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(44f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(68f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(60f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(68.67f)
                arcTo(48.08f, 48.08f, 0f, false, false, 120f, 176f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(116f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _HandPalm!!
    }

@Suppress("ObjectPropertyName")
private var _HandPalm: ImageVector? = null
