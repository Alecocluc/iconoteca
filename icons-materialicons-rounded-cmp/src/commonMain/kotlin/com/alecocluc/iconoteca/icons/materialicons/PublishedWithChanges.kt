package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.PublishedWithChanges: ImageVector
    get() {
        if (_PublishedWithChanges != null) {
            return _PublishedWithChanges!!
        }
        _PublishedWithChanges = ImageVector.Builder(
            name = "PublishedWithChanges",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.95f, 10.23f)
                lineToRelative(-5.66f, 5.66f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-2.83f, -2.83f)
                arcToRelative(0.996f, 0.996f, 0f, true, true, 1.41f, -1.41f)
                lineToRelative(2.12f, 2.12f)
                lineToRelative(4.95f, -4.95f)
                arcToRelative(0.996f, 0.996f, 0f, false, true, 1.41f, 0f)
                curveToRelative(0.4f, 0.39f, 0.4f, 1.02f, 0.01f, 1.41f)
                close()
                moveTo(4f, 12f)
                curveToRelative(0f, -2.33f, 1.02f, -4.42f, 2.62f, -5.88f)
                lineToRelative(1.53f, 1.53f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 7.29f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                horizontalLineTo(4.21f)
                curveToRelative(-0.45f, 0f, -0.67f, 0.54f, -0.35f, 0.85f)
                lineTo(5.2f, 4.7f)
                curveTo(3.24f, 6.52f, 2f, 9.11f, 2f, 12f)
                curveToRelative(0f, 4.75f, 3.32f, 8.73f, 7.76f, 9.75f)
                curveToRelative(0.63f, 0.14f, 1.24f, -0.33f, 1.24f, -0.98f)
                curveToRelative(0f, -0.47f, -0.33f, -0.87f, -0.79f, -0.98f)
                curveTo(6.66f, 18.98f, 4f, 15.8f, 4f, 12f)
                close()
                moveToRelative(18f, 0f)
                curveToRelative(0f, -4.75f, -3.32f, -8.73f, -7.76f, -9.75f)
                curveToRelative(-0.63f, -0.14f, -1.24f, 0.33f, -1.24f, 0.98f)
                curveToRelative(0f, 0.47f, 0.33f, 0.87f, 0.79f, 0.98f)
                curveTo(17.34f, 5.02f, 20f, 8.2f, 20f, 12f)
                curveToRelative(0f, 2.33f, -1.02f, 4.42f, -2.62f, 5.88f)
                lineToRelative(-1.53f, -1.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, 0.36f)
                verticalLineTo(21f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.29f)
                curveToRelative(0.45f, 0f, 0.67f, -0.54f, 0.35f, -0.85f)
                lineTo(18.8f, 19.3f)
                curveToRelative(1.96f, -1.82f, 3.2f, -4.41f, 3.2f, -7.3f)
                close()
            }
        }.build()
        return _PublishedWithChanges!!
    }

@Suppress("ObjectPropertyName")
private var _PublishedWithChanges: ImageVector? = null
