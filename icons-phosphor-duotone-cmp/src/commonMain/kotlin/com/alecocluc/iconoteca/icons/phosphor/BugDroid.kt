package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.BugDroid: ImageVector
    get() {
        if (_BugDroid != null) {
            return _BugDroid!!
        }
        _BugDroid = ImageVector.Builder(
            name = "BugDroid",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 120f)
                verticalLineToRelative(24f)
                arcToRelative(80f, 80f, 0f, false, true, -160f, 0f)
                verticalLineTo(120f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(191.83f, 43.48f)
                lineToRelative(13.83f, -13.82f)
                arcToRelative(8f, 8f, 0f, true, false, -11.32f, -11.32f)
                lineTo(179.79f, 32.9f)
                arcToRelative(87.81f, 87.81f, 0f, false, false, -103.58f, 0f)
                lineTo(61.66f, 18.34f)
                arcTo(8f, 8f, 0f, false, false, 50.34f, 29.66f)
                lineTo(64.17f, 43.48f)
                arcTo(87.72f, 87.72f, 0f, false, false, 40f, 104f)
                verticalLineToRelative(40f)
                arcToRelative(88f, 88f, 0f, false, false, 176f, 0f)
                verticalLineTo(104f)
                arcTo(87.72f, 87.72f, 0f, false, false, 191.83f, 43.48f)
                close()
                moveTo(128f, 32f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, 72f, 72f)
                verticalLineToRelative(8f)
                horizontalLineTo(56f)
                verticalLineToRelative(-8f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 32f)
                close()
                moveToRelative(0f, 184f)
                arcToRelative(72.08f, 72.08f, 0f, false, true, -72f, -72f)
                verticalLineTo(128f)
                horizontalLineTo(200f)
                verticalLineToRelative(16f)
                arcTo(72.08f, 72.08f, 0f, false, true, 128f, 216f)
                close()
                moveTo(144f, 84f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 144f, 84f)
                close()
                moveTo(88f, 84f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 88f, 84f)
                close()
            }
        }.build()
        return _BugDroid!!
    }

@Suppress("ObjectPropertyName")
private var _BugDroid: ImageVector? = null
