package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Blur24: ImageVector
    get() {
        if (_Blur24 != null) {
            return _Blur24!!
        }
        _Blur24 = ImageVector.Builder(
            name = "Blur24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 12f)
                arcToRelative(9f, 9f, 0f, false, true, 13.98f, -7.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6.23f)
                curveToRelative(0.47f, 0.45f, 0.89f, 0.95f, 1.25f, 1.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8.06f)
                curveToRelative(0.24f, 0.48f, 0.44f, 0.98f, 0.59f, 1.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8.88f)
                curveToRelative(0.08f, 0.49f, 0.12f, 0.99f, 0.12f, 1.5f)
                horizontalLineToRelative(-9f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8.95f)
                arcToRelative(8.96f, 8.96f, 0f, false, true, -0.3f, 1.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8.3f)
                curveToRelative(-0.23f, 0.53f, -0.5f, 1.03f, -0.82f, 1.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6.7f)
                arcTo(9f, 9f, 0f, false, true, 3f, 12f)
                close()
            }
        }.build()
        return _Blur24!!
    }

@Suppress("ObjectPropertyName")
private var _Blur24: ImageVector? = null
