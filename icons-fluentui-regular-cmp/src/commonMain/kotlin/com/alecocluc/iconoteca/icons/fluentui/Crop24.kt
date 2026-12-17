package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Crop24: ImageVector
    get() {
        if (_Crop24 != null) {
            return _Crop24!!
        }
        _Crop24 = ImageVector.Builder(
            name = "Crop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 17f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(18.5f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineTo(18.5f)
                horizontalLineTo(8.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineToRelative(-0.01f, -0.18f)
                verticalLineTo(7f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(5.5f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(12.6f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(12.5f)
                close()
                moveTo(8f, 5.5f)
                horizontalLineToRelative(7.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.24f, 3.07f)
                lineToRelative(0.01f, 0.18f)
                verticalLineTo(16f)
                horizontalLineTo(17f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.92f, -0.7f, -1.67f, -1.6f, -1.74f)
                lineTo(15.24f, 7f)
                horizontalLineTo(8f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _Crop24!!
    }

@Suppress("ObjectPropertyName")
private var _Crop24: ImageVector? = null
