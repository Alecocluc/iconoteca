package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Blur28: ImageVector
    get() {
        if (_Blur28 != null) {
            return _Blur28!!
        }
        _Blur28 = ImageVector.Builder(
            name = "Blur28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 14f)
                arcToRelative(11f, 11f, 0f, false, true, 16.55f, -9.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6.98f)
                curveToRelative(0.55f, 0.45f, 1.05f, 0.95f, 1.5f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(9.22f)
                curveToRelative(0.31f, 0.48f, 0.59f, 0.98f, 0.82f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(10.43f)
                curveToRelative(0.16f, 0.49f, 0.3f, 0.99f, 0.39f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(10.96f)
                arcToRelative(11.17f, 11.17f, 0f, false, true, 0.03f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(10.9f)
                curveToRelative(-0.07f, 0.51f, -0.18f, 1.01f, -0.31f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(10.25f)
                curveToRelative(-0.2f, 0.52f, -0.44f, 1.02f, -0.72f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(8.88f)
                curveToRelative(-0.4f, 0.54f, -0.84f, 1.04f, -1.33f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6.33f)
                arcTo(11f, 11f, 0f, false, true, 3f, 14f)
                close()
            }
        }.build()
        return _Blur28!!
    }

@Suppress("ObjectPropertyName")
private var _Blur28: ImageVector? = null
