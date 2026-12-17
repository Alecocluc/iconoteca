package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Crop20: ImageVector
    get() {
        if (_Crop20 != null) {
            return _Crop20!!
        }
        _Crop20 = ImageVector.Builder(
            name = "Crop20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(4.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(6.75f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, 2.75f, 2.75f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(15.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-10f)
                curveTo(6.56f, 14f, 6f, 13.44f, 6f, 12.75f)
                verticalLineToRelative(-10f)
                close()
                moveToRelative(8f, 4.5f)
                verticalLineTo(13f)
                horizontalLineToRelative(1.5f)
                verticalLineTo(7.25f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(5.75f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                close()
            }
        }.build()
        return _Crop20!!
    }

@Suppress("ObjectPropertyName")
private var _Crop20: ImageVector? = null
