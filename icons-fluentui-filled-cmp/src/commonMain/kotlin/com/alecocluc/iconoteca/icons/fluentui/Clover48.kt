package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Clover48: ImageVector
    get() {
        if (_Clover48 != null) {
            return _Clover48!!
        }
        _Clover48 = ImageVector.Builder(
            name = "Clover48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 4f)
                arcToRelative(9.5f, 9.5f, 0f, true, false, 0f, 19f)
                horizontalLineToRelative(8.25f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(13.5f)
                arcTo(9.5f, 9.5f, 0f, false, false, 13.5f, 4f)
                close()
                moveToRelative(-0.03f, 40f)
                arcToRelative(9.45f, 9.45f, 0f, true, true, -0.02f, -18.9f)
                horizontalLineToRelative(8.3f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(8.15f)
                curveToRelative(0f, 5.25f, -4.28f, 9.5f, -9.53f, 9.5f)
                close()
                moveTo(34.5f, 4f)
                arcToRelative(9.5f, 9.5f, 0f, false, true, 0f, 19f)
                horizontalLineToRelative(-8.25f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                verticalLineTo(13.5f)
                arcTo(9.5f, 9.5f, 0f, false, true, 34.5f, 4f)
                close()
                moveToRelative(0f, 40f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 0f, -19f)
                horizontalLineToRelative(-8.25f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(8.25f)
                arcToRelative(9.5f, 9.5f, 0f, false, false, 9.5f, 9.5f)
                close()
            }
        }.build()
        return _Clover48!!
    }

@Suppress("ObjectPropertyName")
private var _Clover48: ImageVector? = null
