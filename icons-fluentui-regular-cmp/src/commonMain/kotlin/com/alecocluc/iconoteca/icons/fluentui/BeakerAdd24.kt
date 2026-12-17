package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BeakerAdd24: ImageVector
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
                moveTo(8f, 4.5f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(6.24f)
                curveToRelative(0f, 0.37f, -0.1f, 0.74f, -0.27f, 1.07f)
                lineToRelative(-3.59f, 6.6f)
                arcTo(1.75f, 1.75f, 0f, false, false, 6.68f, 21f)
                horizontalLineToRelative(5.34f)
                curveToRelative(-0.3f, -0.46f, -0.53f, -0.97f, -0.7f, -1.5f)
                horizontalLineTo(6.67f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.22f, -0.37f)
                lineToRelative(1.97f, -3.63f)
                horizontalLineToRelative(2.88f)
                curveToRelative(0.18f, -0.53f, 0.41f, -1.04f, 0.71f, -1.5f)
                horizontalLineTo(9.25f)
                lineToRelative(0.8f, -1.47f)
                curveToRelative(0.3f, -0.55f, 0.45f, -1.17f, 0.45f, -1.8f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(6.24f)
                curveToRelative(0f, 0.49f, 0.1f, 0.97f, 0.28f, 1.43f)
                curveToRelative(0.41f, -0.3f, 0.86f, -0.53f, 1.34f, -0.72f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -0.12f, -0.71f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(1f)
                arcTo(0.75f, 0.75f, 0f, false, false, 16f, 3f)
                horizontalLineTo(8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(9.5f, 7.5f)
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
