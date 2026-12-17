package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CatchUp16: ImageVector
    get() {
        if (_CatchUp16 != null) {
            return _CatchUp16!!
        }
        _CatchUp16 = ImageVector.Builder(
            name = "CatchUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.84f, 6.32f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.92f, -0.05f)
                lineToRelative(-0.7f, 1.4f)
                curveToRelative(-0.25f, 0.5f, -0.77f, 0.83f, -1.34f, 0.83f)
                horizontalLineTo(2.87f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(1.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.28f)
                lineToRelative(0.7f, -1.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.74f, 0.15f)
                lineToRelative(1.4f, 3.7f)
                curveToRelative(0.15f, 0.42f, 0.71f, 0.45f, 0.9f, 0.06f)
                lineToRelative(0.7f, -1.4f)
                curveToRelative(0.26f, -0.5f, 0.78f, -0.83f, 1.35f, -0.83f)
                horizontalLineToRelative(1.01f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-1.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.45f, 0.28f)
                lineToRelative(-0.7f, 1.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.74f, -0.15f)
                lineToRelative(-1.4f, -3.7f)
                close()
            }
        }.build()
        return _CatchUp16!!
    }

@Suppress("ObjectPropertyName")
private var _CatchUp16: ImageVector? = null
