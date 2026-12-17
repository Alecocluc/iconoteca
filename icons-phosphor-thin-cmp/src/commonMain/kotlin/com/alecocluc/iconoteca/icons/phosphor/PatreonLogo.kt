package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PatreonLogo: ImageVector
    get() {
        if (_PatreonLogo != null) {
            return _PatreonLogo!!
        }
        _PatreonLogo = ImageVector.Builder(
            name = "PatreonLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 44f)
                arcToRelative(60f, 60f, 0f, true, false, 60f, 60f)
                arcTo(60.07f, 60.07f, 0f, false, false, 176f, 44f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(52f, 52f, 0f, true, true, 52f, -52f)
                arcTo(52.06f, 52.06f, 0f, false, true, 176f, 156f)
                close()
                moveTo(80f, 44f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 56f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 80f, 44f)
                close()
                moveToRelative(4f, 164f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _PatreonLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PatreonLogo: ImageVector? = null
