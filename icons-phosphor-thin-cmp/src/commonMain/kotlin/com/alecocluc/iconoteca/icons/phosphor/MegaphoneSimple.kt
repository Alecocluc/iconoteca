package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MegaphoneSimple: ImageVector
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
            ) {
                moveTo(219.41f, 90.5f)
                lineToRelative(-176f, -54f)
                arcTo(12f, 12f, 0f, false, false, 28f, 48f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12.41f, 12.41f, 0f, false, false, 3.45f, -0.5f)
                lineTo(132f, 176.32f)
                verticalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(159.14f)
                lineToRelative(31.39f, -9.63f)
                arcTo(12.06f, 12.06f, 0f, false, false, 228f, 138f)
                verticalLineTo(102f)
                arcTo(12f, 12f, 0f, false, false, 219.41f, 90.5f)
                close()
                moveTo(41.12f, 195.84f)
                arcTo(4f, 4f, 0f, false, true, 36f, 192f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 1.6f, -3.2f)
                arcTo(4f, 4f, 0f, false, true, 40f, 44f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, 1.07f, 0.15f)
                lineTo(132f, 72.05f)
                verticalLineTo(168f)
                close()
                moveTo(180f, 192f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(173.87f)
                lineToRelative(40f, -12.27f)
                close()
                moveToRelative(40f, -54f)
                arcToRelative(4f, 4f, 0f, false, true, -2.88f, 3.84f)
                lineToRelative(-0.05f, 0f)
                lineTo(140f, 165.5f)
                verticalLineToRelative(-91f)
                lineToRelative(77.12f, 23.66f)
                arcTo(4f, 4f, 0f, false, true, 220f, 102f)
                close()
            }
        }.build()
        return _MegaphoneSimple!!
    }

@Suppress("ObjectPropertyName")
private var _MegaphoneSimple: ImageVector? = null
