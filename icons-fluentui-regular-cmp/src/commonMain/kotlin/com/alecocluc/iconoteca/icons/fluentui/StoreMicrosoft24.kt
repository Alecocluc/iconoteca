package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StoreMicrosoft24: ImageVector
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
                moveTo(11.5f, 9.5f)
                verticalLineTo(13f)
                horizontalLineTo(8f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(0f, 8f)
                verticalLineTo(14f)
                horizontalLineTo(8f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(3.5f)
                close()
                moveToRelative(4.5f, -8f)
                verticalLineTo(13f)
                horizontalLineToRelative(-3.5f)
                verticalLineTo(9.5f)
                horizontalLineTo(16f)
                close()
                moveToRelative(0f, 8f)
                verticalLineTo(14f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(3.5f)
                horizontalLineTo(16f)
                close()
                moveTo(8f, 6f)
                verticalLineTo(3.75f)
                curveTo(8f, 2.78f, 8.78f, 2f, 9.75f, 2f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(6f)
                horizontalLineToRelative(5.25f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(11.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 19.25f, 21f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 18.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(8f)
                close()
                moveToRelative(1.5f, -2.25f)
                verticalLineTo(6f)
                horizontalLineToRelative(5f)
                verticalLineTo(3.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                close()
                moveToRelative(-6f, 14.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(7.5f)
                horizontalLineToRelative(-17f)
                verticalLineToRelative(10.75f)
                close()
            }
        }.build()
        return _StoreMicrosoft24!!
    }

@Suppress("ObjectPropertyName")
private var _StoreMicrosoft24: ImageVector? = null
