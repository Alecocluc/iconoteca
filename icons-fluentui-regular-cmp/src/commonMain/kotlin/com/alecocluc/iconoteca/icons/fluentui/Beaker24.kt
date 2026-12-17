package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Beaker24: ImageVector
    get() {
        if (_Beaker24 != null) {
            return _Beaker24!!
        }
        _Beaker24 = ImageVector.Builder(
            name = "Beaker24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6.24f)
                curveToRelative(0f, 0.37f, -0.1f, 0.74f, -0.27f, 1.07f)
                lineToRelative(-3.59f, 6.6f)
                arcTo(1.75f, 1.75f, 0f, false, false, 6.68f, 21f)
                horizontalLineToRelative(10.64f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.54f, -2.59f)
                lineToRelative(-3.59f, -6.6f)
                curveToRelative(-0.18f, -0.33f, -0.27f, -0.7f, -0.27f, -1.07f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 16f, 3f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(2.5f, 6.24f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6.24f)
                curveToRelative(0f, 0.62f, 0.16f, 1.24f, 0.45f, 1.79f)
                lineToRelative(0.8f, 1.47f)
                horizontalLineToRelative(-5.5f)
                lineToRelative(0.8f, -1.47f)
                curveToRelative(0.3f, -0.55f, 0.45f, -1.17f, 0.45f, -1.8f)
                close()
                moveTo(8.43f, 15.5f)
                horizontalLineToRelative(7.14f)
                lineToRelative(1.97f, 3.63f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.22f, 0.37f)
                horizontalLineTo(6.68f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.22f, -0.37f)
                lineToRelative(1.97f, -3.63f)
                close()
            }
        }.build()
        return _Beaker24!!
    }

@Suppress("ObjectPropertyName")
private var _Beaker24: ImageVector? = null
