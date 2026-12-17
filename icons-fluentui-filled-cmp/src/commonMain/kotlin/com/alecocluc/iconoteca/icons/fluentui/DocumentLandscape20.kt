package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentLandscape20: ImageVector
    get() {
        if (_DocumentLandscape20 != null) {
            return _DocumentLandscape20!!
        }
        _DocumentLandscape20 = ImageVector.Builder(
            name = "DocumentLandscape20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                horizontalLineToRelative(-4.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 12f, 8.5f)
                verticalLineTo(4f)
                horizontalLineTo(3.5f)
                curveTo(2.67f, 4f, 2f, 4.67f, 2f, 5.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(13f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(10f)
                close()
                moveToRelative(-0.25f, -1f)
                horizontalLineTo(13.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(4.25f)
                lineTo(17.75f, 9f)
                close()
            }
        }.build()
        return _DocumentLandscape20!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentLandscape20: ImageVector? = null
