package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.RobloxCreatorStudio: ImageVector
    get() {
        if (_RobloxCreatorStudio != null) {
            return _RobloxCreatorStudio!!
        }
        _RobloxCreatorStudio = ImageVector.Builder(
            name = "RobloxCreatorStudio",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330.3f, 329.5f)
                lineTo(349f, 259.7f)
                lineTo(498.9f, 299.9f)
                lineTo(440f, 519.5f)
                lineTo(24f, 408f)
                lineTo(64.2f, 258.2f)
                lineTo(330.3f, 329.5f)
                close()
                moveToRelative(221.2f, -226f)
                lineTo(511.3f, 253.3f)
                lineTo(245.2f, 182f)
                lineTo(226.5f, 251.8f)
                lineTo(76.6f, 211.7f)
                lineTo(135.5f, -8f)
                lineTo(551.5f, 103.5f)
                close()
            }
        }.build()
        return _RobloxCreatorStudio!!
    }

@Suppress("ObjectPropertyName")
private var _RobloxCreatorStudio: ImageVector? = null
