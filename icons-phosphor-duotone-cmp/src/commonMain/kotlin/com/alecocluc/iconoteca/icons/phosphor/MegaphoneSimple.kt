package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MegaphoneSimple: ImageVector
    get() {
        if (_MegaphoneSimple != null) {
            return _MegaphoneSimple!!
        }
        _MegaphoneSimple = ImageVector.Builder(
            name = "MegaphoneSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 69.09f)
                verticalLineTo(170.91f)
                lineTo(42.24f, 199.67f)
                arcTo(8f, 8f, 0f, false, true, 32f, 192f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 10.24f, -7.67f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.54f, 86.66f)
                lineToRelative(-176.06f, -54f)
                arcTo(16f, 16f, 0f, false, false, 24f, 48f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                arcToRelative(16f, 16f, 0f, false, false, 4.52f, -0.65f)
                lineTo(128f, 181.73f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineToRelative(-29.9f)
                lineToRelative(28.54f, -8.75f)
                arcTo(16.09f, 16.09f, 0f, false, false, 232f, 138f)
                verticalLineTo(102f)
                arcTo(16.09f, 16.09f, 0f, false, false, 220.54f, 86.66f)
                close()
                moveTo(128f, 165f)
                lineTo(40f, 192f)
                verticalLineTo(48f)
                lineToRelative(88f, 27f)
                close()
                moveToRelative(48f, 27f)
                horizontalLineTo(144f)
                verticalLineTo(176.82f)
                lineTo(176f, 167f)
                close()
                moveToRelative(40f, -54f)
                lineToRelative(-0.11f, 0f)
                lineTo(144f, 160.08f)
                verticalLineTo(79.92f)
                lineToRelative(71.89f, 22f)
                lineToRelative(0.11f, 0f)
                verticalLineToRelative(36f)
                close()
            }
        }.build()
        return _MegaphoneSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneSimple: ImageVector? = null
