package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TagLockAccent16: ImageVector
    get() {
        if (_TagLockAccent16 != null) {
            return _TagLockAccent16!!
        }
        _TagLockAccent16 = ImageVector.Builder(
            name = "TagLockAccent16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.65f, 1.95f)
                lineTo(1.89f, 6.68f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(3.3f, 3.29f)
                curveToRelative(0.5f, 0.48f, 1.23f, 0.57f, 1.81f, 0.25f)
                verticalLineTo(10f)
                arcToRelative(2f, 2f, 0f, false, true, 1.5f, -1.94f)
                verticalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, 3.98f, -2.84f)
                lineToRelative(0.02f, -2.15f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.52f, -1.51f)
                lineToRelative(-3.27f, 0.01f)
                curveToRelative(-0.4f, 0f, -0.78f, 0.16f, -1.06f, 0.44f)
                close()
            }
        }.build()
        return _TagLockAccent16!!
    }

@Suppress("ObjectPropertyName")
private var _TagLockAccent16: ImageVector? = null
