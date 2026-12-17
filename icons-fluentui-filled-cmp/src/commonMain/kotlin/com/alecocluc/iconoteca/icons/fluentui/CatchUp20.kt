package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CatchUp20: ImageVector
    get() {
        if (_CatchUp20 != null) {
            return _CatchUp20!!
        }
        _CatchUp20 = ImageVector.Builder(
            name = "CatchUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.67f, 7.14f)
                curveToRelative(0.1f, -0.2f, 0.38f, -0.18f, 0.46f, 0.02f)
                lineToRelative(2.33f, 6.2f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.23f, 0.14f)
                lineToRelative(1.22f, -2.6f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, 0.23f, -0.15f)
                horizontalLineToRelative(1.06f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -1.5f)
                horizontalLineToRelative(-1.06f)
                curveToRelative(-0.68f, 0f, -1.3f, 0.4f, -1.59f, 1f)
                lineToRelative(-1.22f, 2.6f)
                curveToRelative(-0.1f, 0.2f, -0.38f, 0.2f, -0.46f, -0.01f)
                lineToRelative(-2.33f, -6.2f)
                arcTo(1.75f, 1.75f, 0f, false, false, 6.3f, 6.5f)
                lineTo(5.1f, 9.1f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.22f, 0.14f)
                horizontalLineTo(3.8f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(1.07f)
                curveToRelative(0.67f, 0f, 1.29f, -0.4f, 1.58f, -1f)
                lineToRelative(1.22f, -2.6f)
                close()
            }
        }.build()
        return _CatchUp20!!
    }

@Suppress("ObjectPropertyName")
private var _CatchUp20: ImageVector? = null
