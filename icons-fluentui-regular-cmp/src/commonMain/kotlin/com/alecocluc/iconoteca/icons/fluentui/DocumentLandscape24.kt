package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentLandscape24: ImageVector
    get() {
        if (_DocumentLandscape24 != null) {
            return _DocumentLandscape24!!
        }
        _DocumentLandscape24 = ImageVector.Builder(
            name = "DocumentLandscape24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 0.28f, 0.23f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-6f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5.5f)
                horizontalLineTo(4f)
                close()
                moveToRelative(15.38f, 5f)
                lineTo(15.5f, 6.62f)
                verticalLineTo(10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.38f)
                close()
                moveToRelative(-3.8f, -5.91f)
                lineToRelative(5.83f, 5.82f)
                curveToRelative(0.37f, 0.37f, 0.59f, 0.9f, 0.59f, 1.42f)
                verticalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10.17f)
                arcToRelative(2f, 2f, 0f, false, true, 1.42f, 0.59f)
                close()
            }
        }.build()
        return _DocumentLandscape24!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLandscape24: ImageVector? = null
