package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddSquareMultiple24: ImageVector
    get() {
        if (_AddSquareMultiple24 != null) {
            return _AddSquareMultiple24!!
        }
        _AddSquareMultiple24 = ImageVector.Builder(
            name = "AddSquareMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 3f)
                curveTo(4.01f, 3f, 3f, 4f, 3f, 5.25f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 1.24f, 1f, 2.25f, 2.25f, 2.25f)
                horizontalLineToRelative(11f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-11f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(4.5f, 5.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(11f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-11f)
                close()
                moveTo(7.75f, 21f)
                curveToRelative(-0.98f, 0f, -1.81f, -0.63f, -2.12f, -1.5f)
                horizontalLineToRelative(10.62f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(5.63f)
                curveToRelative(0.87f, 0.3f, 1.5f, 1.14f, 1.5f, 2.12f)
                verticalLineToRelative(8.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 16.25f, 21f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(3f, -14.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(11.5f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11.5f)
                horizontalLineTo(7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(10f)
                verticalLineTo(7.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _AddSquareMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _AddSquareMultiple24: ImageVector? = null
