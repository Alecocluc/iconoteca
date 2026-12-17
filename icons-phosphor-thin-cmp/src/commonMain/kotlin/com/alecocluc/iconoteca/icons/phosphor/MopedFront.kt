package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MopedFront: ImageVector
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
                moveTo(208f, 44f)
                horizontalLineTo(163.77f)
                arcToRelative(36f, 36f, 0f, false, false, -71.54f, 0f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(92.23f)
                arcToRelative(36.06f, 36.06f, 0f, false, false, 17.34f, 26.91f)
                arcTo(60.11f, 60.11f, 0f, false, false, 68f, 136f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(4f)
                arcToRelative(28f, 28f, 0f, false, false, 56f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(136f)
                arcToRelative(60.11f, 60.11f, 0f, false, false, -41.57f, -57.09f)
                arcTo(36.06f, 36.06f, 0f, false, false, 163.77f, 52f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(148f, 216f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                verticalLineTo(168f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                close()
                moveToRelative(32f, -80f)
                verticalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(156f)
                verticalLineTo(168f)
                arcToRelative(28f, 28f, 0f, false, false, -56f, 0f)
                verticalLineToRelative(36f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(136f)
                arcToRelative(52f, 52f, 0f, false, true, 104f, 0f)
                close()
                moveTo(128f, 76f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 128f, 76f)
                close()
            }
        }.build()
        return _MopedFront!!
    }

@Suppress("ObjectPropertyName")
private var _MopedFront: ImageVector? = null
