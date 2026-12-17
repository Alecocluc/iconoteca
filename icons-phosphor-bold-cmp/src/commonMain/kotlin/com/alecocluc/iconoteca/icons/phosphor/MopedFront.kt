package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.MopedFront: ImageVector
    get() {
        if (_MopedFront != null) {
            return _MopedFront!!
        }
        _MopedFront = ImageVector.Builder(
            name = "MopedFront",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(170.32f)
                arcToRelative(44f, 44f, 0f, false, false, -84.64f, 0f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(85.68f)
                arcToRelative(43.89f, 43.89f, 0f, false, false, 9f, 16.73f)
                arcTo(68f, 68f, 0f, false, false, 60f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(96f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                horizontalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(136f)
                arcToRelative(68f, 68f, 0f, false, false, -34.72f, -59.27f)
                arcToRelative(43.89f, 43.89f, 0f, false, false, 9f, -16.73f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(136f, 220f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(164f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(36f, -24f)
                horizontalLineTo(160f)
                verticalLineTo(164f)
                arcToRelative(32f, 32f, 0f, false, false, -64f, 0f)
                verticalLineToRelative(32f)
                horizontalLineTo(84f)
                verticalLineTo(136f)
                arcToRelative(44f, 44f, 0f, false, true, 88f, 0f)
                close()
                moveTo(108f, 48f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 48f)
                close()
            }
        }.build()
        return _MopedFront!!
    }

@Suppress("ObjectPropertyName")
private var _MopedFront: ImageVector? = null
