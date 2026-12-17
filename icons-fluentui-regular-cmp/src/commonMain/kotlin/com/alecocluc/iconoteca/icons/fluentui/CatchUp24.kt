package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CatchUp24: ImageVector
    get() {
        if (_CatchUp24 != null) {
            return _CatchUp24!!
        }
        _CatchUp24 = ImageVector.Builder(
            name = "CatchUp24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.28f, 8.16f)
                curveToRelative(0.08f, -0.2f, 0.37f, -0.21f, 0.46f, 0f)
                lineToRelative(3.24f, 7.76f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 3.17f, 0.12f)
                lineToRelative(1.6f, -3.13f)
                curveToRelative(0.13f, -0.25f, 0.39f, -0.41f, 0.67f, -0.41f)
                horizontalLineToRelative(0.64f)
                arcToRelative(2f, 2f, 0f, true, false, 0.2f, -1.5f)
                horizontalLineToRelative(-0.84f)
                curveToRelative(-0.85f, 0f, -1.62f, 0.47f, -2f, 1.23f)
                lineToRelative(-1.6f, 3.13f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.46f, -0.01f)
                lineToRelative(-3.24f, -7.77f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -3.23f, 0.01f)
                lineToRelative(-1.2f, 2.94f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0.47f)
                horizontalLineTo(4.73f)
                arcToRelative(2f, 2f, 0f, true, false, 0.2f, 1.5f)
                horizontalLineTo(6f)
                curveToRelative(0.92f, 0f, 1.74f, -0.55f, 2.09f, -1.4f)
                lineToRelative(1.2f, -2.94f)
                close()
            }
        }.build()
        return _CatchUp24!!
    }

@Suppress("ObjectPropertyName")
private var _CatchUp24: ImageVector? = null
