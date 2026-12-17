package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.PatreonLogo: ImageVector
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
                moveTo(170f, 36f)
                arcToRelative(73.68f, 73.68f, 0f, false, false, -50f, 19.53f)
                arcTo(20f, 20f, 0f, false, false, 100f, 36f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 56f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(36f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(164.5f)
                arcTo(74f, 74f, 0f, true, false, 170f, 36f)
                close()
                moveTo(96f, 204f)
                horizontalLineTo(68f)
                verticalLineTo(60f)
                horizontalLineTo(96f)
                close()
                moveToRelative(74f, -44f)
                arcToRelative(50f, 50f, 0f, true, true, 50f, -50f)
                arcTo(50.06f, 50.06f, 0f, false, true, 170f, 160f)
                close()
            }
        }.build()
        return _PatreonLogo!!
    }

@Suppress("ObjectPropertyName")
private var _PatreonLogo: ImageVector? = null
