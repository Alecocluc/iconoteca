package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Screencast: ImageVector
    get() {
        if (_Screencast != null) {
            return _Screencast!!
        }
        _Screencast = ImageVector.Builder(
            name = "Screencast",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 60f)
                verticalLineTo(196f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(172f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(36f)
                verticalLineTo(64f)
                horizontalLineTo(48f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(60f)
                arcTo(20f, 20f, 0f, false, true, 44f, 40f)
                horizontalLineTo(212f)
                arcTo(20f, 20f, 0f, false, true, 232f, 60f)
                close()
                moveTo(36f, 176f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcTo(28f, 28f, 0f, false, false, 36f, 176f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(44.05f, 44.05f, 0f, false, true, 44f, 44f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcTo(68.07f, 68.07f, 0f, false, false, 36f, 136f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(84.09f, 84.09f, 0f, false, true, 84f, 84f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                arcTo(108.12f, 108.12f, 0f, false, false, 36f, 96f)
                close()
            }
        }.build()
        return _Screencast!!
    }

@Suppress("ObjectPropertyName")
private var _Screencast: ImageVector? = null
