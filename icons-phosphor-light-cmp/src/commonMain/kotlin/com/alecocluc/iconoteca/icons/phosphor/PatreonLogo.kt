package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PatreonLogo: ImageVector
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
                moveTo(176f, 42f)
                arcToRelative(62f, 62f, 0f, true, false, 62f, 62f)
                arcTo(62.07f, 62.07f, 0f, false, false, 176f, 42f)
                close()
                moveToRelative(0f, 112f)
                arcToRelative(50f, 50f, 0f, true, true, 50f, -50f)
                arcTo(50.06f, 50.06f, 0f, false, true, 176f, 154f)
                close()
                moveTo(80f, 42f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 56f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(80f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 80f, 42f)
                close()
                moveToRelative(2f, 166f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(80f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _PatreonLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PatreonLogo: ImageVector? = null
