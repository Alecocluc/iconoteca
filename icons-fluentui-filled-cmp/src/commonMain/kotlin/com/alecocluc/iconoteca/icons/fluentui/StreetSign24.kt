package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StreetSign24: ImageVector
    get() {
        if (_StreetSign24 != null) {
            return _StreetSign24!!
        }
        _StreetSign24 = ImageVector.Builder(
            name = "StreetSign24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(3.38f)
                curveToRelative(0.6f, 0f, 1.17f, 0.24f, 1.59f, 0.66f)
                lineToRelative(2.81f, 2.81f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-2.81f, 2.81f)
                curveToRelative(-0.42f, 0.42f, -1f, 0.66f, -1.6f, 0.66f)
                horizontalLineTo(13f)
                verticalLineToRelative(6.75f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineToRelative(-2.5f)
                curveTo(8.56f, 22f, 8f, 21.44f, 8f, 20.75f)
                verticalLineTo(14f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 14f, 3f, 13f, 3f, 11.75f)
                verticalLineToRelative(-3.5f)
                curveTo(3f, 7.01f, 4f, 6f, 5.25f, 6f)
                horizontalLineTo(8f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(-2f, 16f)
                horizontalLineToRelative(2f)
                verticalLineTo(14f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(6.5f)
                close()
            }
        }.build()
        return _StreetSign24!!
    }

@Suppress("ObjectPropertyName")
private var _StreetSign24: ImageVector? = null
