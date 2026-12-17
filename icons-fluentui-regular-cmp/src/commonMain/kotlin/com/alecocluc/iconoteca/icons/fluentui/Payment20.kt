package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Payment20: ImageVector
    get() {
        if (_Payment20 != null) {
            return _Payment20!!
        }
        _Payment20 = ImageVector.Builder(
            name = "Payment20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(2f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 4f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 18f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 15.25f, 16f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 13.25f)
                verticalLineToRelative(-6.5f)
                close()
                moveTo(4.75f, 5f)
                curveTo(3.78f, 5f, 3f, 5.78f, 3f, 6.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(14f)
                verticalLineTo(6.75f)
                curveTo(17f, 5.78f, 16.22f, 5f, 15.25f, 5f)
                horizontalLineTo(4.75f)
                close()
                moveTo(17f, 9f)
                horizontalLineTo(3f)
                verticalLineToRelative(4.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(9f)
                close()
            }
        }.build()
        return _Payment20!!
    }

@Suppress("ObjectPropertyName")
private var _Payment20: ImageVector? = null
