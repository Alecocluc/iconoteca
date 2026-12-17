package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BinFull24: ImageVector
    get() {
        if (_BinFull24 != null) {
            return _BinFull24!!
        }
        _BinFull24 = ImageVector.Builder(
            name = "BinFull24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.16f, 3.38f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.82f, -1.26f)
                lineToRelative(-14f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.34f, 0.63f)
                verticalLineToRelative(7f)
                curveTo(2f, 20.55f, 3.46f, 22f, 5.25f, 22f)
                horizontalLineToRelative(13.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.45f, 3.25f, -3.25f)
                verticalLineToRelative(-7f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(21f)
                verticalLineTo(7.75f)
                curveTo(21f, 6.78f, 20.22f, 6f, 19.25f, 6f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(-3.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(11f)
                horizontalLineTo(5.3f)
                lineToRelative(11.86f, -7.62f)
                close()
                moveTo(14.5f, 10f)
                verticalLineToRelative(1f)
                horizontalLineTo(11f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(3.25f)
                close()
                moveToRelative(5f, 1f)
                horizontalLineTo(16f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(3f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineTo(11f)
                close()
            }
        }.build()
        return _BinFull24!!
    }

@Suppress("ObjectPropertyName")
private var _BinFull24: ImageVector? = null
