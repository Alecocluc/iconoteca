package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CatchUp16: ImageVector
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
                moveTo(6.74f, 6.67f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.48f, 0f)
                lineToRelative(-0.32f, 0.91f)
                curveToRelative(-0.24f, 0.7f, -0.9f, 1.17f, -1.65f, 1.17f)
                horizontalLineTo(3.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -1.5f)
                horizontalLineToRelative(1.04f)
                curveToRelative(0.1f, 0f, 0.2f, -0.07f, 0.24f, -0.17f)
                lineToRelative(0.32f, -0.91f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.3f, 0f)
                lineToRelative(1.11f, 3.16f)
                curveToRelative(0.08f, 0.22f, 0.4f, 0.22f, 0.48f, 0f)
                lineToRelative(0.32f, -0.91f)
                curveToRelative(0.24f, -0.7f, 0.9f, -1.17f, 1.65f, -1.17f)
                horizontalLineToRelative(1.04f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 1.5f)
                horizontalLineTo(11.7f)
                curveToRelative(-0.1f, 0f, -0.2f, 0.07f, -0.24f, 0.17f)
                lineToRelative(-0.32f, 0.9f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.3f, 0f)
                lineTo(6.74f, 6.68f)
                close()
            }
        }.build()
        return _CatchUp16!!
    }

@Suppress("ObjectPropertyName")
private var _CatchUp16: ImageVector? = null
