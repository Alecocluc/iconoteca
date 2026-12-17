package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CameraDome24: ImageVector
    get() {
        if (_CameraDome24 != null) {
            return _CameraDome24!!
        }
        _CameraDome24 = ImageVector.Builder(
            name = "CameraDome24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 16f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, 5f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, -11f)
                close()
                moveToRelative(-4f, 5.5f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveTo(2f, 3.75f)
                curveTo(2f, 2.78f, 2.78f, 2f, 3.75f, 2f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.7f, -0.4f, 1.3f, -1f, 1.58f)
                verticalLineTo(13f)
                arcToRelative(9f, 9f, 0f, true, true, -18f, 0f)
                verticalLineTo(6.83f)
                curveToRelative(-0.6f, -0.28f, -1f, -0.88f, -1f, -1.58f)
                verticalLineToRelative(-1.5f)
                close()
                moveTo(4.5f, 7f)
                verticalLineToRelative(6f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 15f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-15f)
                close()
                moveToRelative(-0.75f, -3.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(3.75f)
                close()
            }
        }.build()
        return _CameraDome24!!
    }

@Suppress("ObjectPropertyName")
private var _CameraDome24: ImageVector? = null
