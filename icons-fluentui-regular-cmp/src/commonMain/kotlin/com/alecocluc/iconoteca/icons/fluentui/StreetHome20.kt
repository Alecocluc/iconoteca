package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StreetHome20: ImageVector
    get() {
        if (_StreetHome20 != null) {
            return _StreetHome20!!
        }
        _StreetHome20 = ImageVector.Builder(
            name = "StreetHome20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(15f)
                close()
                moveTo(4.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 7.95f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineTo(9.5f)
                curveToRelative(0f, -0.44f, 0.2f, -0.85f, 0.52f, -1.14f)
                lineToRelative(3.5f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.96f, 0f)
                lineToRelative(3.5f, 3f)
                curveToRelative(0.33f, 0.29f, 0.52f, 0.7f, 0.52f, 1.14f)
                verticalLineTo(14f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(4f)
                verticalLineTo(7.95f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 3f)
                close()
                moveToRelative(7.83f, 3.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, 0f)
                lineToRelative(-3.5f, 3f)
                arcTo(0.5f, 0.5f, 0f, false, false, 8f, 9.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, -0.38f)
                lineToRelative(-3.5f, -3f)
                close()
                moveTo(11.5f, 11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(14f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(-7f, -7f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
            }
        }.build()
        return _StreetHome20!!
    }

@Suppress("ObjectPropertyName")
private var _StreetHome20: ImageVector? = null
