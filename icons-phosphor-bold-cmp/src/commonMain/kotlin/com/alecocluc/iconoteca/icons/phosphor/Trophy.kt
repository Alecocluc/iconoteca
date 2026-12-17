package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Trophy: ImageVector
    get() {
        if (_Trophy != null) {
            return _Trophy!!
        }
        _Trophy = ImageVector.Builder(
            name = "Trophy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 60f)
                horizontalLineTo(212f)
                verticalLineTo(56f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 56f)
                verticalLineToRelative(4f)
                horizontalLineTo(24f)
                arcTo(20f, 20f, 0f, false, false, 4f, 80f)
                verticalLineTo(96f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, 44f)
                horizontalLineToRelative(0.77f)
                arcTo(84.18f, 84.18f, 0f, false, false, 116f, 195.15f)
                verticalLineTo(212f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(195.11f)
                curveToRelative(30.94f, -4.51f, 56.53f, -26.2f, 67f, -55.11f)
                horizontalLineToRelative(1f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                verticalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 232f, 60f)
                close()
                moveTo(28f, 96f)
                verticalLineTo(84f)
                horizontalLineTo(44f)
                verticalLineToRelative(28f)
                curveToRelative(0f, 1.21f, 0f, 2.41f, 0.09f, 3.61f)
                arcTo(20f, 20f, 0f, false, true, 28f, 96f)
                close()
                moveToRelative(160f, 15.1f)
                curveToRelative(0f, 33.33f, -26.71f, 60.65f, -59.54f, 60.9f)
                arcTo(60f, 60f, 0f, false, true, 68f, 112f)
                verticalLineTo(60f)
                horizontalLineTo(188f)
                close()
                moveTo(228f, 96f)
                arcToRelative(20f, 20f, 0f, false, true, -16.12f, 19.62f)
                curveToRelative(0.08f, -1.5f, 0.12f, -3f, 0.12f, -4.52f)
                verticalLineTo(84f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _Trophy!!
    }

@Suppress("ObjectPropertyName")
private var _Trophy: ImageVector? = null
