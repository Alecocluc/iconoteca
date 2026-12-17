package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Home12: ImageVector
    get() {
        if (_Home12 != null) {
            return _Home12!!
        }
        _Home12 = ImageVector.Builder(
            name = "Home12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.37f, 1.22f)
                arcToRelative(1f, 1f, 0f, false, true, 1.26f, 0f)
                lineToRelative(3.81f, 3.1f)
                curveToRelative(0.36f, 0.28f, 0.56f, 0.7f, 0.56f, 1.16f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(8.5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(7.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7f, 7f)
                horizontalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5.48f)
                curveToRelative(0f, -0.46f, 0.2f, -0.88f, 0.56f, -1.17f)
                lineToRelative(3.81f, -3.09f)
                close()
            }
        }.build()
        return _Home12!!
    }

@Suppress("ObjectPropertyName")
private var _Home12: ImageVector? = null
