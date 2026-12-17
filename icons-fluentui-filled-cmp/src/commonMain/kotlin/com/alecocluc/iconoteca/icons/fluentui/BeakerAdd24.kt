package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BeakerAdd24: ImageVector
    get() {
        if (_BeakerAdd24 != null) {
            return _BeakerAdd24!!
        }
        _BeakerAdd24 = ImageVector.Builder(
            name = "BeakerAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 4.5f)
                verticalLineToRelative(6.24f)
                curveToRelative(0f, 0.37f, -0.1f, 0.74f, -0.27f, 1.07f)
                lineTo(7.53f, 14f)
                horizontalLineToRelative(4.5f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, 3.09f, -2.55f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.12f, -0.71f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 16f, 3f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(-2.28f, 11f)
                horizontalLineToRelative(4.6f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, 0.7f, 5.5f)
                horizontalLineTo(6.68f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -1.54f, -2.59f)
                lineToRelative(1.58f, -2.91f)
                close()
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0.5f, 8.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                close()
            }
        }.build()
        return _BeakerAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _BeakerAdd24: ImageVector? = null
