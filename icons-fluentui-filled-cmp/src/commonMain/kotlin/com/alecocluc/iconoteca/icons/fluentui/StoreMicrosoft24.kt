package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StoreMicrosoft24: ImageVector
    get() {
        if (_StoreMicrosoft24 != null) {
            return _StoreMicrosoft24!!
        }
        _StoreMicrosoft24 = ImageVector.Builder(
            name = "StoreMicrosoft24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.75f)
                verticalLineTo(6f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 21f)
                horizontalLineToRelative(14.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 22f, 18.25f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(16f)
                verticalLineTo(3.75f)
                curveTo(16f, 2.78f, 15.22f, 2f, 14.25f, 2f)
                horizontalLineToRelative(-4.5f)
                curveTo(8.78f, 2f, 8f, 2.78f, 8f, 3.75f)
                close()
                moveToRelative(1.75f, -0.25f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(-5f)
                verticalLineTo(3.75f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                close()
                moveTo(8f, 13f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(3.5f)
                verticalLineTo(13f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0f, 4.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(8f)
                close()
                moveToRelative(8f, -4.5f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(9.5f)
                horizontalLineTo(16f)
                verticalLineTo(13f)
                close()
                moveToRelative(-3.5f, 4.5f)
                verticalLineTo(14f)
                horizontalLineTo(16f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _StoreMicrosoft24!!
    }

@Suppress("ObjectPropertyName")
private var _StoreMicrosoft24: ImageVector? = null
